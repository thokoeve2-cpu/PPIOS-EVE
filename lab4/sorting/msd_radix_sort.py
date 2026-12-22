
from typing import TypeVar, Callable, Optional, List

T = TypeVar("T")


def msd_radix_sort(
    data: List[T],
    key: Optional[Callable[[T], int]] = None
) -> List[T]:

    if key is None:
        key = lambda x: x

    items = list(data)

    for item in items:
        value = key(item)
        if not isinstance(value, int) or isinstance(value, bool):
            raise TypeError("MSD Radix Sort requires integer keys.")

    negatives = [item for item in items if key(item) < 0]
    non_negatives = [item for item in items if key(item) >= 0]

    def sort_digits(values, position, descending=False):
        if len(values) <= 1 or position < 0:
            return values

        buckets = [[] for _ in range(10)]

        for item in values:
            digit = (abs(key(item)) // (10 ** position)) % 10
            buckets[digit].append(item)

        order = range(9, -1, -1) if descending else range(10)

        result = []

        for digit in order:
            bucket = buckets[digit]

            if bucket:
                result.extend(
                    sort_digits(bucket, position - 1, descending)
                )

        return result

    def sort_group(values, descending=False):
        if not values:
            return []

        max_digits = len(str(max(abs(key(x)) for x in values)))

        return sort_digits(values, max_digits - 1, descending)

    sorted_negatives = sort_group(negatives, descending=True)
    sorted_non_negatives = sort_group(non_negatives)

    return sorted_negatives + sorted_non_negatives
