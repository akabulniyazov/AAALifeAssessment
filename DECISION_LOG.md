# Decision Log

## AAA Life — SDET Technical Assessment

### 1. Scope interpretation and timeboxing

Focus areas:
- Deliver working UI + API coverage
- Keep code clean and readable
- Avoid over-engineering

Time allocation:
- Setup & structure: 25%
- API tests: 40%
- UI tests: 20%
- Documentation: 15%

---

### 2. Test selection and coverage rationale

#### UI

Scenario 1:
- Login positive test

Scenario 2:
- Login negative test

Scenario 3:
- End to end flow
  - Open site
  - Login with valid credentials
  - Add product to cart
  - Go to cart and provide info
  - Checkout and validate success message

---

#### API

Selected:
- Booking lifecycle (Create → Delete → Update)

Reason:
- Covers core functionality
- Provides strong validation signal
- Enables both positive and negative testing

Includes:
- Happy path validation
- Schema validation
- Negative scenarios (invalid data)

---

### 3. Stability and data strategies

- Test data stored in JSON files
- Avoid hardcoding values
- Reusable utilities for API and UI
- Minimal dependencies between tests

---

### 4. Project structure decisions

- Page Object Model for UI
- Separate API utilities
- Clear separation:
    - tests
    - pages
    - utils

### Utilities
- Driver management
- Config reader
- API utilities
- JSON parsing helpers

Reason:
- Improves maintainability
- Makes scaling easier

---

### 5. Next steps (if more time provided)

- Add CI/CD pipeline (GitHub Actions)
- Improve reporting (ExtentReports)
- Add more UI flows beyond login
- Add retry mechanism for flaky tests
- Introduce environment configs (dev/stage)
- Add parallel execution

