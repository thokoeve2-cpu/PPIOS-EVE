# Travel Booking System

A Java 17 console-based travel booking project. The domain model represents passengers, bookings, flights, hotels, travel packages, vehicles, payments, travel documents and related travel services.

## 1. Requirements and implementation status

| Requirement | Implementation in this project |
|---|---|
| Domain model | 50 model types in `com.travelbooking.model`, including classes and enums |
| Custom exceptions | 12 custom exception classes |
| Services | 3 service classes |
| User interface | `ConsoleMenu` with booking management options |
| Entry point | `App` |
| Production source files | 67 Java files |
| Test source files | 30 Java files |
| Unit tests | 297 tests passed; 0 failures, 0 errors, 0 skipped |
| Instruction coverage | 90.35% |
| Branch coverage | 86.63% |

The model type count includes enums, which are not counted as ordinary Java classes. The project contains 12 custom exception classes. Test and coverage figures are from the latest successful `mvn clean test` run.

**Current CLI scope:** The console menu supports viewing system information, creating bookings, adding items to bookings, finding bookings, confirming bookings, cancelling bookings, viewing the total number of bookings and exiting the application.

## 2. Technology

- Java 17
- Maven
- JUnit 5
- JaCoCo for test coverage

## 3. Project structure

```text
src/
  main/
    java/com/travelbooking/
      App.java
      cli/
        ConsoleMenu.java
      exception/
        [12 custom exception classes]
      model/
        [50 domain model types: classes and enums]
      service/
        BookingService.java
        FlightSearchService.java
        PaymentService.java
  test/
    java/com/travelbooking/
      [unit test classes]
pom.xml
README.md
```

## 4. Class documentation

The tables below describe the fields, principal behaviours and direct associations visible in the Java source. Standard constructors and simple accessors are not repeated in the behaviour column unless they are important to the type.

### 4.1 Application and user interface

| Type | Fields / state | Main methods and purpose | Associations |
|---|---|---|---|
| `App` | No instance fields | `main(String[] args)` starts the application and runs the console menu | Creates `ConsoleMenu` |
| `ConsoleMenu` | Uses a local `Scanner` and a local running flag | `run()` displays the menu, prints system information, handles invalid choices and exits | Uses Java `Scanner`; delegates application start from `App` |

### 4.2 Domain model

| Type | Fields | Main methods / behaviours | Associations |
|---|---|---|---|
| `Address` | `street`, `city`, `country`, `postalCode` | `format()`, `isInCity()`; validates required address values | None |
| `Aircraft` | `registration`, `model`, `seats` | `setModel()`, `addSeat()`, `availableSeats()`; prevents duplicate seat numbers | Contains `Seat` objects |
| `Airline` | `code`, `name`, `supportEmail` | `rename()`, `setSupportEmail()`, `hasCode()`; validates airline code and email | None |
| `Airport` | `code`, `name`, `city` | `rename()`, `serves()`; validates airport code and checks its city | References `City` |
| `Amenity` *(enum)* | Enum constants: `WIFI`, `AIR_CONDITIONING`, `TV`, `MINIBAR`, `BALCONY`, `SEA_VIEW`, `PARKING`, `POOL`, `GYM` | Defines available room amenities | Used by `HotelRoom` |
| `AvailabilityCalendar` | `inventory` map of dates to capacity | `setCapacity()`, `hasCapacity()`, `allocate()`, `remaining()` | Uses `LocalDate` and Java collections |
| `Baggage` | `tag`, `weightKg`, `maxWeightKg`, `checkedIn` | `setWeight()`, `checkIn()`, `isOverLimit()`; validates baggage weight and check-in state | None |
| `Booking` | `reference`, `leadPassenger`, `createdOn`, `status`, `passengers`, `itemDescriptions` | `addPassenger()`, `addItem()`, `confirm()`, `cancel()`, `complete()`, `passengerCount()`; controls booking state transitions | References and contains `Passenger` objects; uses `BookingStatus` |
| `BookingItem` | `description`, `price`, `quantity` | `subtotal()`, `isComplimentary()` | Uses `BigDecimal` |
| `BookingSearch` | `passengerName`, `status` | `matches()` filters a booking by status and passenger name | Examines `Booking` and its `Passenger` objects; uses `BookingStatus` |
| `BookingStatus` *(enum)* | `PENDING`, `CONFIRMED`, `CANCELLED`, `COMPLETED` | Defines booking states | Used by `Booking`, `BookingSearch` and `BookingService` |
| `CancellationPolicy` | `freeCancellationHours`, `feePercentage` | `isFree()`, `fee()` calculates whether cancellation is free and the applicable fee | Uses `LocalDateTime`, `BigDecimal` |
| `CarRental` | `rentalId`, `vehicle`, `pickupDate`, `returnDate`, `dailyRate` | `calculateCost()`, `includes()` calculates rental cost and checks whether a date is within the rental period | References `Vehicle` |
| `City` | `name`, `country`, `timeZone` | `setTimeZone()`, `displayName()`; validates the time zone and formats the city name | References `Country` |
| `ContactInfo` | `email`, `phone` | `setEmail()`, `setPhone()`, `hasEmail()`; validates contact details | None |
| `Country` | `code`, `name`, `callingCode` | `rename()`, `setCallingCode()`, `matches()` | None |
| `Coupon` | `code`, `type`, `value`, `expiry`, `usesRemaining` | `validOn()`, `discount()`, `consume()`; checks expiry and remaining uses and calculates a discount | Uses `CouponType`, `LocalDate`, `BigDecimal` |
| `CouponType` *(enum)* | `FIXED`, `PERCENTAGE` | Defines coupon discount calculation type | Used by `Coupon` |
| `Destination` | `destinationId`, `name`, `description`, `city`, `featured` | `updateDetails()`, `feature()`, `removeFeature()`, `displayLocation()` | References `City` |
| `DocumentType` *(enum)* | `PASSPORT`, `VISA`, `NATIONAL_ID` | Defines travel-document types | Used by `TravelDocument` |
| `Flight` | `number`, `airline`, `from`, `to`, `aircraft`, `departure`, `arrival`, `status` | `reschedule()`, `setStatus()`, `durationMinutes()`, `bookable()`, `routeIs()` | References `Airline`, two `Airport` objects and `Aircraft`; uses `FlightStatus` |
| `FlightSearchCriteria` | `from`, `to`, `date`, `passengers` | `matches()` checks route, date, bookability and available seats | Examines `Flight`; uses `LocalDate` |
| `FlightStatus` *(enum)* | `SCHEDULED`, `BOARDING`, `DEPARTED`, `ARRIVED`, `DELAYED`, `CANCELLED` | Defines flight states | Used by `Flight` |
| `Hotel` | `id`, `name`, `address`, `category`, `rooms`, `rates`, `rating` | `rename()`, `addRoom()`, `addRate()`, `rate()`, `availableRooms()`, `findRooms()` | Contains `HotelRoom` and `HotelRate`; references `Address` and `HotelCategory` |
| `HotelCategory` *(enum)* | `ONE_STAR`, `TWO_STAR`, `THREE_STAR`, `FOUR_STAR`, `FIVE_STAR` | Defines hotel categories | Used by `Hotel` |
| `HotelRate` | `code`, `currency`, `nightlyPrice`, `from`, `to` | `changePrice()`, `applies()`, `total()` | Uses `BigDecimal` and `LocalDate` |
| `HotelRoom` | `number`, `type`, `capacity`, `amenities`, `status` | `addAmenity()`, `removeAmenity()`, `reserve()`, `release()`, `takeOutOfService()`, `accommodates()`, `available()` | Uses `RoomType`, `Amenity` and `RoomStatus` |
| `HotelSearchCriteria` | `city`, `checkIn`, `checkOut`, `guests`, `minimumRating` | `matches()`, `nights()` checks a hotel's city and rating and calculates stay length | Examines `Hotel`; uses `LocalDate` |
| `Invoice` | `invoiceNumber`, `bookingReference`, `total`, `issueDate`, `dueDate`, `settled` | `extendDueDate()`, `settle()`, `overdue()` | Refers to a booking by its reference string; uses `BigDecimal` and `LocalDate` |
| `Itinerary` | `id`, `activities`, `startDate`, `endDate` | `setDates()`, `addActivity()`, `removeActivity()`, `durationDays()` | Uses `LocalDate` and a list of activity descriptions |
| `Notification` | `recipient`, `message`, `read`, `created` | `markRead()`, `updateMessage()`, `isUnread()` | None |
| `Passenger` | `id`, `firstName`, `lastName`, `birthDate`, `contact` | `rename()`, `setBirthDate()`, `ageOn()`, `fullName()` | References `ContactInfo` |
| `PassengerManifest` | `passengers` | `add()`, `remove()`, `size()`, `snapshot()`; prevents duplicate passenger IDs | Contains `Passenger` objects |
| `Payment` | `paymentId`, `bookingReference`, `amount`, `method`, `status`, `createdAt` | `markPaid()`, `markFailed()`, `refund()`, `refundable()`; controls payment state | Uses `PaymentMethod` and `PaymentStatus`; refers to booking by reference string |
| `PaymentMethod` *(enum)* | `CARD`, `CASH`, `BANK_TRANSFER`, `MOBILE_MONEY` | Defines payment methods | Used by `Payment` |
| `PaymentStatus` *(enum)* | `PENDING`, `PAID`, `FAILED`, `REFUNDED` | Defines payment states | Used by `Payment` |
| `PriceQuote` | `base`, `taxes`, `fees` | `total()`, `updateTaxes()`, `updateFees()` calculates and updates quote components | Uses `BigDecimal` |
| `Review` | `author`, `score`, `comment`, `date` | `editComment()`, `isPositive()` | Uses `LocalDate` |
| `RoomStatus` *(enum)* | `AVAILABLE`, `RESERVED`, `OUT_OF_SERVICE` | Defines room availability states | Used by `HotelRoom` |
| `RoomType` *(enum)* | `SINGLE`, `DOUBLE`, `TWIN`, `FAMILY`, `SUITE` | Defines room types | Used by `HotelRoom` |
| `Seat` | `number`, `seatClass`, `window`, `occupied` | `reserve()`, `release()`, `available()`, `isWindow()` | Uses `SeatClass` |
| `SeatClass` *(enum)* | `ECONOMY`, `PREMIUM_ECONOMY`, `BUSINESS`, `FIRST` | Defines aircraft seat classes | Used by `Seat` |
| `Transfer` | `transferId`, `pickup`, `dropoff`, `pickupTime`, `fare`, `assigned` | `assignDriver()`, `changeFare()`, `isAssigned()` | Uses `LocalDateTime` and `BigDecimal` |
| `TravelDocument` | `number`, `country`, `type`, `expiry` | `renewUntil()`, `validOn()`, `daysRemaining()` | Uses `DocumentType` and `LocalDate` |
| `TravelInsurance` | `policyNumber`, `premium`, `start`, `end`, `active` | `cancel()`, `covers()` | Uses `BigDecimal` and `LocalDate` |
| `TravelPackage` | `code`, `title`, `destinations`, `basePrice`, `availablePlaces` | `rename()`, `setPrice()`, `addDestination()`, `reservePlaces()`, `releasePlaces()`, `priceFor()` | Contains `Destination` objects |
| `Vehicle` | `registration`, `type`, `seats`, `status`, `make`, `model` | `setDescription()`, `rent()`, `returnVehicle()`, `scheduleMaintenance()`, `fits()`, `available()` | Uses `VehicleType` and `VehicleStatus` |
| `VehicleStatus` *(enum)* | `AVAILABLE`, `RENTED`, `MAINTENANCE` | Defines vehicle states | Used by `Vehicle` |
| `VehicleType` *(enum)* | `ECONOMY`, `COMPACT`, `SUV`, `VAN`, `LUXURY` | Defines vehicle categories | Used by `Vehicle` |
| `VisaRequirement` | `nationality`, `destination`, `required`, `minimumValidityDays` | `requiresVisa()`, `updateValidityDays()`, `documentMeetsValidity()` | Represents a rule that can be checked against a document's remaining validity |

### 4.3 Service layer

| Type | Fields | Main methods / behaviours | Associations and exceptions |
|---|---|---|---|
| `BookingService` | `bookings` map keyed by booking reference | `create()`, `find()`, `confirm()`, `cancel()`, `byStatus()`, `count()` | Stores `Booking`; uses `BookingStatus`; throws `DuplicateBookingException`, `BookingNotFoundException` and `PassengerNotFoundException` |
| `FlightSearchService` | `flights` list | `addFlight()`, `search()`, `requireBookable()` | Stores and searches `Flight` using `FlightSearchCriteria`; throws `FlightNotAvailableException` |
| `PaymentService` | `payments` map keyed by payment ID | `register()`, `charge()`, `refund()`, `get()` | Stores `Payment`; throws `PaymentFailedException` and `RefundNotAllowedException` |

### 4.4 Custom exceptions

All 12 custom exceptions extend `RuntimeException`. Each provides a constructor accepting a message and a no-argument constructor with a default message.

| Exception | Purpose |
|---|---|
| `BookingNotFoundException` | A requested booking reference cannot be found |
| `DocumentExpiredException` | A travel document has expired |
| `DuplicateBookingException` | A booking with the same reference already exists |
| `FlightNotAvailableException` | A requested flight cannot be booked |
| `HotelNotAvailableException` | No suitable hotel room is available |
| `InsufficientCapacityException` | Requested capacity is not available |
| `InvalidCouponException` | A coupon is invalid or expired |
| `InvalidTravelDateException` | A travel date is invalid |
| `PassengerNotFoundException` | A required passenger cannot be found |
| `PaymentFailedException` | A payment could not be completed or found |
| `RefundNotAllowedException` | A payment is not eligible for refund |
| `SeatAlreadyReservedException` | A selected seat is already reserved |

The exception types above are defined in the project. The source currently shows explicit service-layer use of `BookingNotFoundException`, `DuplicateBookingException`, `PassengerNotFoundException`, `FlightNotAvailableException`, `PaymentFailedException` and `RefundNotAllowedException`. The other custom exceptions are available for domain error handling but are not thrown by the three current service implementations shown here.

## 5. Build, run and test

Run these commands from the directory containing `pom.xml`.

### Run all tests

```bash
mvn clean test
```

### Build the project

```bash
mvn package
```

### Run the application through Maven

```bash
mvn exec:java -Dexec.mainClass=com.travelbooking.App
```

### Run the packaged JAR

If the Maven build produces the configured JAR:

```bash
java -jar target/travel-booking-system-1.0.0.jar
```

### Generate the JaCoCo coverage report

```bash
mvn clean test
```

Open the generated report:

```text
target/site/jacoco/index.html
```

The report is generated by the JaCoCo Maven plugin configured in `pom.xml`.

## 6. Design overview

The project separates responsibilities into packages:

- **Model:** stores travel-related information and implements domain rules and state changes.
- **Service:** coordinates booking, flight search and payment operations.
- **Exception:** defines application-specific runtime exceptions.
- **CLI:** handles console input and output.
- **Application entry point:** starts the console interface.

The model uses object associations where one domain object refers to or contains another. Examples include a `Flight` referencing its `Airline`, departure and arrival `Airport` objects and `Aircraft`; a `Hotel` containing rooms and rates; and a `Booking` containing passengers.

## 7. Notes on current scope

- - `ConsoleMenu` provides options to create bookings, add booking items, find bookings, confirm bookings, cancel bookings, view the total booking count, display system information and exit.
- `BookingService`, `FlightSearchService` and `PaymentService` maintain in-memory collections; the source shown does not implement database or file persistence.
- `Invoice` and `Payment` link to a booking through a booking-reference string rather than a direct `Booking` object field.
- `BookingItem` is a separate price-and-quantity model; the current `Booking` stores item descriptions as strings.
- `AvailabilityCalendar` maintains date-based capacity in memory.
- The custom exception package contains 12 exception classes, but not every exception is currently thrown by the three service classes.

