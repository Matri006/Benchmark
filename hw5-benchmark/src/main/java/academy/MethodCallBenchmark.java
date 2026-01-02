package academy;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Warmup(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(1)
public class MethodCallBenchmark {
    private Student student;
    private Method reflection;
    private MethodHandle handle;
    private Function<Student, String> lambda;

    @Setup
    public void setup() throws Throwable {
        student = new Student("Masha", 20);
        reflection = Student.class.getMethod("name");
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        handle = lookup.findVirtual(Student.class, "name", MethodType.methodType(String.class));
        CallSite callSite = LambdaMetafactory.metafactory(
                lookup,
                "apply",
                MethodType.methodType(Function.class),
                MethodType.methodType(Object.class, Object.class),
                handle,
                MethodType.methodType(String.class, Student.class));
        lambda = (Function<Student, String>) callSite.getTarget().invokeExact();
    }

    @Benchmark
    public void directMethodCall(Blackhole blackhole) {
        String res = student.name();
        blackhole.consume(res);
    }

    @Benchmark
    public void reflectionMethodInvocation(Blackhole blackhole)
            throws InvocationTargetException, IllegalAccessException {
        String res = (String) reflection.invoke(student);
        blackhole.consume(res);
    }

    @Benchmark
    public void methodHandleInvocation(Blackhole blackhole) throws Throwable {
        String result = (String) handle.invoke(student);
        blackhole.consume(result);
    }

    @Benchmark
    public void lambdaFunctionCall(Blackhole blackhole) {
        String result = lambda.apply(student);
        blackhole.consume(result);
    }
}
