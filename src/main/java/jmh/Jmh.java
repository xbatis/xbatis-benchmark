/*
 *  Copyright (c) 2024-2026, Ai东 (abc-127@live.cn) xbatis.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License").
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS,WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and limitations under the License.
 *
 */

package jmh;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import orm.benchmark.flex.FlexTest;
import orm.benchmark.plus.PlusTest;
import orm.benchmark.xbatis.XbatisTest;

public class Jmh {

    private static void runTest() throws RunnerException {
        System.out.println("=====" + new XbatisTest().list());
//        System.out.println("====="+new XbatisTest().join().get(0));
        // System.out.println("====="+new PlusTest().join().get(0));

        if (1 == 1) {
            return;
        }

        System.out.println(">>>>XbatisJmhTest>>>>>>>>");
        Object d = new XbatisTest().getById(1);
        d = new XbatisTest().getById(1);
        System.out.println(d);
        new XbatisTest().paging("1", 1, 1);

        System.out.println("=====" + new XbatisTest().join().get(0));

        System.out.println(">>>>FlexJmhTest>>>>>>>>");
        Object d2 = new FlexTest().getById(1);
        System.out.println(d2);
        new FlexTest().paging("1", 1, 1);

        System.out.println("=====" + new FlexTest().join().get(0));

        System.out.println(">>>>PlusJmhTest>>>>>>>>");
        Object d3 = new PlusTest().getById(1);
        System.out.println(d3);
        new PlusTest().paging("1", 1, 1);

//        System.out.println(d.equals(d2));
//        System.out.println(d.equals(d3));
//        System.out.println(d2.equals(d3));

        System.out.println("=====" + new PlusTest().join().get(0));
    }

    private static void runLoopTest(int id) throws RunnerException {
        XbatisTest xbatisTest = new XbatisTest();
        FlexTest flexTest = new FlexTest();
        PlusTest plusTest = new PlusTest();

        Object d = xbatisTest.getById(1);
        long loopCnt = 100000L;
        long start = 0l;

        for (int i = 0; i < loopCnt; i++) {
            d = xbatisTest.getById(1);
        }

        start = System.currentTimeMillis();
        for (int i = 0; i < loopCnt; i++) {
            d = xbatisTest.getById(1);
        }
        System.out.println("xbatis:" + (System.currentTimeMillis() - start) + "  " + d);


        Object d2 = flexTest.getById(id);

        for (int i = 0; i < loopCnt; i++) {
            d2 = flexTest.getById(1);
        }

        start = System.currentTimeMillis();
        for (int i = 0; i < loopCnt; i++) {
            d2 = flexTest.getById(id);
        }
        System.out.println("flex:" + (System.currentTimeMillis() - start) + "  " + d2);


        Object d3 = plusTest.getById(id);

        for (int i = 0; i < loopCnt; i++) {
            d3 = plusTest.getById(1);
        }

        start = System.currentTimeMillis();
        for (int i = 0; i < loopCnt; i++) {
            d3 = plusTest.getById(id);
        }
        System.out.println("plus:" + (System.currentTimeMillis() - start) + "  " + d3);

        System.out.println(d.equals(d2));
        System.out.println(d.equals(d3));
        System.out.println(d2.equals(d3));
    }


    private static void runJmh() throws RunnerException {
        Options opt = new OptionsBuilder()
//                .addProfiler("async", "libPath=/Users/apple/Downloads/async-profiler-4.6-macos/lib/libasyncProfiler.dylib;output=flamegraph;event=itimer;dir=target/profiler")
//                .exclude(PlusJmhTest.class.getSimpleName())
//                .exclude(FlexJmhTest.class.getSimpleName())
//                .exclude(XbatisJmhTest.class.getSimpleName())
                //.include(GetterTest.class.getSimpleName())
//                .exclude("testGetter")
//                .exclude("list300")
//                .include("list")
//                .include("list")
                //.include("getBy")
                //.exclude(PlusJmhTest.class.getSimpleName())
                //               .exclude(FlexJmhTest.class.getSimpleName())
                //               .exclude(XbatisJmhTest.class.getSimpleName())
                .build();
        new Runner(opt).run();
    }


    public static void main(String[] args) throws RunnerException {
        //runTest();
        runJmh();
        //runLoopTest(1);
    }
}
