* Test to prove that Morphia find works with nested objects but fails when the nested object is altered e.g. encrypted by lifecycle methods.
* `Filters.eq("subEntity", entity.getSubEntity())`
* Enabling "encryption" in MyEntityListener will fail the test.
