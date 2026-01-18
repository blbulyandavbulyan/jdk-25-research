/// This package represents an example for flexible constructor bodies in case if parent entity needs to have another entity,
/// which we should fill with some fields.
/// It is possible to do without this feature, but most probably it will look ugly, unless if you create a builder for [examples.flexibleconstructors.heavyinitialization.Dependency] entity which is required for [examples.flexibleconstructors.abstractmethod.AbstractEntity].
/// * Nice example for jdk25, see: [examples.flexibleconstructors.heavyinitialization.solution.OwnerJdk25]
/// * Ugly example see (prior jdk25) see: [examples.flexibleconstructors.heavyinitialization.Owner]
package examples.flexibleconstructors.heavyinitialization;