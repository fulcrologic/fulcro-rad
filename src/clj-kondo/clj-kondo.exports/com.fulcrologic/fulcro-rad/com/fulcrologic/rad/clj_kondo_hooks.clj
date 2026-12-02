(ns com.fulcrologic.rad.clj-kondo-hooks
  (:require [clj-kondo.hooks-api :as api]))

(defn defoption
  [{:keys [node]}]
  (let [[_ sym docstring] (:children node)
        doc-node (if (and docstring (api/string-node? docstring))
                   docstring
                   (api/string-node (str (when docstring (api/sexpr docstring)))))
        new-node (api/list-node
                   [(api/token-node 'def)
                    sym
                    doc-node
                    ;; Only used for analysis: options evaluate to keywords.
                    (api/keyword-node :option)])]
    {:node new-node}))
