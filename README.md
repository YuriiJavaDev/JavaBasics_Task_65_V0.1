# Vending Machine (JavaBasics_Task_65_V0.1)

## 📖 Description
This project simulates the payment processing unit of a smart vending machine. It introduces interactive user input using the **Scanner** class, allowing the system to capture real-time payment data in a floating-point format.

## 📋 Requirements Compliance
Task 65:
**Read a double payment value from the user and display a confirmation message.**

**Requirements:**
- Utilize the `Scanner` class for input.
- Store the input in a `double` variable named `customerPayment`.
- Display the prompt: "Please enter the payment amount: ".
- Output the result as: "Amount deposited: ...".

## 🚀 Architectural Stack
- **Input/Output Stream**: Utilizing `java.util.Scanner` bound to `System.in` for console interaction.
- **Resource Management**: Implementation of `scanner.close()` to adhere to best practices in memory and stream management.

## 🏗️ Implementation Details
- **Token Parsing**: The `nextDouble()` method is used to parse the input stream directly into a 64-bit floating-point number.
- **Data Flow**: Captures raw user input, converts it to a numeric type for potential calculation, and returns it to the console.

## 📋 Expected result
```text
Please enter the payment amount: 5.75
Amount deposited: 5.75
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── VendingMachine.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

import java.util.Scanner;
import java.util.Locale;

public class VendingMachine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.print("Please enter the payment amount: ");
        double customerPayment = scanner.nextDouble();

        System.out.println("Amount deposited: " + customerPayment);

        scanner.close();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
