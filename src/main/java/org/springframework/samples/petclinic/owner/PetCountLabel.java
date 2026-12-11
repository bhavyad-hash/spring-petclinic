package org.springframework.samples.petclinic.owner;

/** The label shown next to an owner for how many pets they have. */
public final class PetCountLabel {

	private PetCountLabel() {
	}

	public static String of(int count) {
		if (count < 0) {
			throw new IllegalArgumentException("count must not be negative");
		}
		return count == 1 ? "1 pet" : count + " pets";
	}

}
