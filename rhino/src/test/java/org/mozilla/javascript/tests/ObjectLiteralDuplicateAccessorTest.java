/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/. */

package org.mozilla.javascript.tests;

import org.junit.jupiter.api.Test;
import org.mozilla.javascript.testutils.Utils;

class ObjectLiteralDuplicateAccessorTest {
    @Test
    void valueReplacesGetter() {
        Utils.assertWithAllModes_ES6(
                "2,3,4,5",
                "var k = Symbol();\n"
                        + "var o = {\n"
                        + "  get a() { return 1; }, a: 2,\n"
                        + "  get 7() { return 1; }, 7: 3,\n"
                        + "  get [k]() { return 1; }, [k]: 4,\n"
                        + "  get m() { return 1; }, m() { return 5; }\n"
                        + "};\n"
                        + "[o.a, o[7], o[k], o.m()].join()");
    }

    @Test
    void valueDoesNotCallSetter() {
        Utils.assertWithAllModes_ES6(
                "0:2:true",
                "var calls = 0;\n"
                        + "var o = { set a(v) { calls++; }, a: 2 };\n"
                        + "var d = Object.getOwnPropertyDescriptor(o, 'a');\n"
                        + "calls + ':' + d.value + ':' + (d.writable && d.enumerable &&"
                        + " d.configurable)");
    }

    @Test
    void spreadReplacesGetter() {
        Utils.assertWithAllModes_ES6(
                3, "var o = { get a() { return 1; }, ...{ a: 3 } };\n" + "o.a");
    }

    @Test
    void propertyKeepsItsPosition() {
        Utils.assertWithAllModes_ES6(
                "a,b", "Object.keys({ get a() { return 1; }, b: 2, a: 3 }).join()");
    }

    @Test
    void accessorReplacesValue() {
        Utils.assertWithAllModes_ES6(
                "2,undefined",
                "var o = { a: 1, get a() { return 2; }, get b() { return 1; }, b: 2, set b(v) {}"
                        + " };\n"
                        + "[o.a, String(o.b)].join()");
    }

    @Test
    void protoStillSetsPrototype() {
        Utils.assertWithAllModes_ES6(
                "1:a",
                "var o = { get a() { return 0; }, __proto__: { b: 1 } };\n"
                        + "o.b + ':' + Object.keys(o)");
    }
}
