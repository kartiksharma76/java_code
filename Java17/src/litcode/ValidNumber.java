package litcode;

class ValidNumber {

	public static boolean isNumber(String s) {

		boolean digitSeen = false;
		boolean dotSeen = false;
		boolean exponentSeen = false;

		for (int i = 0; i < s.length(); i++) {

			char ch = s.charAt(i);

			// Digit
			if (Character.isDigit(ch)) {

				digitSeen = true;
			}

			// Dot
			else if (ch == '.') {

				if (dotSeen || exponentSeen) {
					return false;
				}

				dotSeen = true;
			}

			// Exponent
			else if (ch == 'e' || ch == 'E') {

				if (exponentSeen || !digitSeen) {
					return false;
				}

				exponentSeen = true;

				// Digit required after exponent
				digitSeen = false;
			}

			// Sign
			else if (ch == '+' || ch == '-') {

				if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {

					return false;
				}
			}

			// Invalid character
			else {

				return false;
			}
		}

		return digitSeen;
	}

	public static void main(String[] args) {

		String s = "2e10";

		boolean result = isNumber(s);

		System.out.println("Valid Number = " + result);
	}
}