# Chapter 9 written exercises

## Java language features and SOLID

- Calling the superclass constructor initializes the state inherited by the subclass. This helps a subtype preserve its base type's invariants, a prerequisite for the Liskov Substitution Principle. Behaviour still has to obey the base type's contract.
- A generic collection works with new element types without edits to its implementation, illustrating the Open/Closed Principle. A generic bound such as `Comparable<T>` can also express a dependency on the behaviour an algorithm needs.
- A `private` field lets a class change its internal representation while clients keep using its public methods. That helps keep a class's implementation concerns with the class responsible for them.
- An interface reference allows a caller to rely on an abstraction. For example, a manager can use any worker that implements `IWorker`. This supports Dependency Inversion. A small interface also helps clients depend only on the operations they actually use, as in Interface Segregation.

## Report responsibilities

`Report` violates the Single Responsibility Principle. Its generation logic can change when the report format changes, while file output and email delivery can each change for independent reasons. Keep report generation in `Report`. Give file output to a `ReportFileWriter` and email delivery to a `ReportEmailer`, with each receiving the generated report text.
