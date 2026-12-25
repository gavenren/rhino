/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/. */

package org.mozilla.javascript.tests;

import org.junit.jupiter.api.Test;
import org.mozilla.javascript.testutils.Utils;

class ObjectRestNumericKeyTest {
    @Test
    void numericVariableAsComputedKey() {
        Utils.assertWithAllModes_ES6(
                "5:a",
                "function f(o) {\n"
                        + "  var k = 0;\n"
                        + "  var {[k]: v, ...rest} = o;\n"
                        + "  return v + ':' + Object.keys(rest);\n"
                        + "}\n"
                        + "f({0: 5, a: 2})");
    }

    @Test
    void numericExpressionAsComputedKey() {
        Utils.assertWithAllModes_ES6(
                "5:0,a",
                "function f(o) {\n"
                        + "  var k = 0;\n"
                        + "  var {[k + 1]: v, ...rest} = o;\n"
                        + "  return v + ':' + Object.keys(rest);\n"
                        + "}\n"
                        + "f({0: 4, 1: 5, a: 2})");
    }

    @Test
    void numericParameterAsComputedKey() {
        Utils.assertWithAllModes_ES6(
                "5:0,a",
                "function f(o, k) {\n"
                        + "  var {[k]: v, ...rest} = o;\n"
                        + "  return v + ':' + Object.keys(rest);\n"
                        + "}\n"
                        + "function g() { return f({0: 4, 1: 5, a: 2}, 1); }\n"
                        + "g()");
    }
}
