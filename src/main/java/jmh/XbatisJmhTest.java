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

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.infra.Blackhole;
import orm.benchmark.xbatis.Init;
import orm.benchmark.xbatis.XbatisTest;


public class XbatisJmhTest extends BaseJmh {

    private final XbatisTest test = new XbatisTest();

    @Setup(Level.Trial)
    public void init() {
        Init.init();
    }

    @Benchmark
    public void getById(Blackhole blackhole) {
        blackhole.consume(test.getById(1));
    }

    @Benchmark
    public void list(Blackhole blackhole) {
        blackhole.consume(test.list());
    }

//    @Benchmark
//    public void list300(Blackhole blackhole) {
//        blackhole.consume(test.list300());
//    }


    @Benchmark
    public void paging(Blackhole blackhole) {
        blackhole.consume(test.paging("admin", 1, 30));
    }

    @Benchmark
    public void join(Blackhole blackhole) {
        blackhole.consume(test.join());
    }
}
