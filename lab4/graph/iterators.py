
from typing import Generic, TypeVar, Callable, Optional, List, Iterator

T = TypeVar("T")


class GraphIterator(Generic[T], Iterator[T]):
    def __init__(
        self,
        items: List[T],
        reverse: bool = False,
        readonly: bool = False,
        remove_callback: Optional[Callable[[T], None]] = None
    ):
        self._items = list(items)
        self._reverse = reverse
        self._readonly = readonly
        self._remove_callback = remove_callback

        self._position = (
            len(self._items) - 1 if reverse else 0
        )
        self._last_index = None

    def __iter__(self):
        return self

    def __next__(self):
        if self._reverse:
            if self._position < 0:
                self._last_index = None
                raise StopIteration

            index = self._position
            self._position -= 1

        else:
            if self._position >= len(self._items):
                self._last_index = None
                raise StopIteration

            index = self._position
            self._position += 1

        self._last_index = index
        return self._items[index]

    def prev(self):
        if self._reverse:
            next_position = self._position + 1

            if next_position >= len(self._items):
                raise StopIteration

            self._position = next_position

        else:
            next_position = self._position - 1

            if next_position < 0:
                raise StopIteration

            self._position = next_position

        self._last_index = self._position
        return self._items[self._last_index]

    @property
    def current(self):
        if self._last_index is None:
            raise StopIteration("No current element")

        return self._items[self._last_index]

    def remove_current(self):
        if self._readonly:
            raise TypeError(
                "Cannot remove through a read-only iterator"
            )

        if self._last_index is None:
            raise RuntimeError("No current element to remove")

        if self._remove_callback is None:
            raise RuntimeError(
                "No removal operation is available"
            )

        index = self._last_index
        value = self._items[index]

        self._remove_callback(value)

        self._items.pop(index)

        if self._reverse:
            if index < self._position:
                self._position += 1
        else:
            if index < self._position:
                self._position -= 1

        self._last_index = None
        return value


class ConstGraphIterator(GraphIterator[T]):
    def __init__(self, items: List[T], reverse: bool = False):
        super().__init__(
            items,
            reverse=reverse,
            readonly=True
        )


class ReverseGraphIterator(GraphIterator[T]):
    def __init__(
        self,
        items: List[T],
        readonly: bool = False,
        remove_callback: Optional[Callable[[T], None]] = None
    ):
        super().__init__(
            items,
            reverse=True,
            readonly=readonly,
            remove_callback=remove_callback
        )


class ConstReverseGraphIterator(ConstGraphIterator[T]):
    def __init__(self, items: List[T]):
        super().__init__(items, reverse=True)
