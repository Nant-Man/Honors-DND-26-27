import java.util.Collections;
import java.util.Arrays;

public class SortedArrayList<E extends Comparable<E>> extends MyArrayList<E>{

	
	@Override
	public boolean contains(E obj) {
		return super.contains(obj);
	}
	
	//May not contain more than one of the same object
	@Override
	public boolean add(E obj) {
		int insertIndex = Collections.binarySearch(Arrays.asList(internalArray), obj);
		if (insertIndex >= 0) {
			return false;
		}
		super.add((insertIndex + 1) * -1, obj);
		return true;
	}
	
	@Override
	public boolean remove(E obj) {
		int locationIndex = Collections.binarySearch(Arrays.asList(internalArray), obj);
		if (locationIndex < 0) {
			return false;
		}
		super.remove(locationIndex);
		return true;
	}
	
	public E min() {
		if (objectCount == 0) {
			return null;
		}
		return get(0);
	}
	
	public E max() {
		if (objectCount == 0) {
			return null;
		}
		return get(objectCount - 1);
	}

}
