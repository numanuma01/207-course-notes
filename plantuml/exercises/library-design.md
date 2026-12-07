# Chapter 8 exercises

## 1. Library design

A <u>library</u> lets <u>members</u> borrow <u>items</u>. Each <u>item</u> has a <u>title</u> and a unique <u>catalogue number</u>. <u>Books</u> can be borrowed for <u>three weeks</u> and <u>DVDs</u> for <u>one week</u>. Some <u>items</u> are reference-only. <u>Members</u> log in with a <u>member number</u> and can place a <u>hold</u> on an <u>item</u> that is on <u>loan</u>. <u>Librarians</u> can add new <u>items</u> to the <u>catalogue</u> and waive a member's <u>late fee</u>.

| Noun | Decision |
| --- | --- |
| Member, Librarian | Separate roles with different responsibilities. |
| Item | Abstract class for the attributes shared by every catalogue entry. |
| Title, catalogue number, member number | Attributes of an item or member. |
| Books, DVDs | Values of the loanable item's media format. The format determines the loan period. |
| Three weeks, one week | Loan periods of 21 and 7 days, respectively. |
| Hold, loan, late fee | Objects that represent ongoing obligations or requests. |
| Catalogue | Owns the rules for inserting and looking up items by unique number. |
| Library | The system as a whole. Its item and member lookups belong to the catalogue and member directory. |

| Verb phrase | Responsibility |
| --- | --- |
| Borrow items | A member requests a loan. A loanable item checks availability and creates the loan with its format's due date. |
| Log in with a member number | The member directory resolves the number to a registered member. |
| Place a hold | A member requests a hold. The loanable item checks for an active loan and stores the hold with the requesting member. |
| Add new items | A librarian adds an item through the catalogue, which enforces number uniqueness. |
| Waive a late fee | A librarian requests the waiver and the fee records its waived status. |

Both item types inherit their title and catalogue number from `Item`. The `Borrowable` interface exposes lending and hold operations for `LoanableItem`. `ReferenceItem` has the shared catalogue attributes. The specification gives members and librarians different behaviour and supplies only a member number for member identity, so the roles use separate classes.

[Library class diagram](library-uml-starter.puml)

## 2. Place a hold

1. `MemberDirectory` looks up the account by member number and returns the `Member`.
2. `Catalogue` resolves the selected catalogue number to an `Item`. The hold flow applies to a `Borrowable` item.
3. The `Member` requests a hold from that item. `LoanableItem` checks its active loan and rejects the request if the item is available.
4. `LoanableItem` creates a `Hold` linked to the requesting `Member`, adds it to its holds, and returns it as confirmation.

`LoanableItem` answers whether it is on loan by checking its optional active loan. This makes the availability check local to the same object that accepts the hold. A separate loan registry could answer by indexing active loans by catalogue number, which would help with reporting across many items. In that design, the hold operation would need to coordinate with the registry so a return cannot invalidate the check before the hold is recorded.

## 3. Reserve a study room

**Primary actor** — Student.

**Preconditions** — The student is signed in and has selected a room, a date, and a time slot.

**Trigger** — The student submits the reservation request.

**Success outcome** — The system records one reservation for that student, room, and time slot and displays the reservation details.

1. The student submits the selected room, date, and time slot.
2. The system checks whether the room is available for the requested slot.
3. The system records the reservation, enforcing that the room has no overlapping reservation at the time of recording.
4. The system displays the confirmation with the room, date, and time.

- **2a or 3a. The slot has become unavailable.** The system tells the student that the room is already reserved for that time and offers a return to room and time selection. This request creates no reservation.
- **3b. The system cannot record the reservation.** The system reports that the reservation was unsuccessful and offers a retry. This request creates no reservation.
