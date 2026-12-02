(ns com.fulcrologic.rad.options-util-spec
  (:require
    [com.fulcrologic.rad.options-util :refer [defoption]]
    [fulcro-spec.core :refer [specification assertions =>]]))

(defoption sample-option "A sample option.")
(defoption undocumented-option)

(specification "defoption"
  (assertions
    "Defines the expected qualified keyword"
    sample-option => :com.fulcrologic.rad.options-util-spec/sample-option
    "Attaches standard documentation metadata"
    (:doc (meta #'sample-option)) => "A sample option."
    "Allows an omitted docstring"
    undocumented-option => :com.fulcrologic.rad.options-util-spec/undocumented-option
    (:doc (meta #'undocumented-option)) => ""))
