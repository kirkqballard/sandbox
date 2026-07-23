package org.kqballard;

import java.time.Month;
import java.time.Period;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Scanner;
import java.util.SortedSet;
import java.util.StringJoiner;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;

class Tester implements ITester {

	public static final String FOO = "foo";

	
	public static void go(short i) {}
	public static void go(Short i) {}
	public static void go(long i) {}

	public static void call(String[] args) {
		String FOO = "bar";
		System.out.println(args);
		System.out.println(args[1]);
	}
	public static void main(String[] args) {
		
		Calendar cal = Calendar.getInstance();
		cal.set(2000, Calendar.AUGUST, 30);
		cal.roll(Calendar.MONTH, 7);
		System.out.println("" + cal.get(Calendar.DATE) + "-" + cal.get(Calendar.MONTH) + "-" + cal.get(Calendar.YEAR));
		cal.add(Calendar.MONTH, 11);
		
		Integer i1 = new Integer(1);
		Integer i2 = i1;
		i1++;
		System.out.println(i1);
		System.out.println(i2);
		
		StringBuilder sb = new StringBuilder();
		for (String arg : args) {
			if (sb.indexOf(arg) < 1)
				sb.append(arg + " ");
		}
		System.out.println(sb.toString());
		Scanner sc = new Scanner(sb.toString());
		while (sc.hasNext()) {
			if (sc.hasNextInt())
				System.out.print(sc.nextInt() + " ");
			else
				sc.next();
		}
		
//		Properties props = new Properties();
//		Stream.of(props.getProperty("a"), new Integer(props.getProperty("b")))
//		.forEach(s -> System.out.print(s));
		
		System.out.println();
		int j = 0;
		int[] f = {2,4};
		do
			for (int i : f)
				System.out.print(i + " ");
		while (j++ < 1);
		
		System.out.println();
		Supplier<String> i = () -> "Car";
		Consumer<String> c = x -> System.out.print(x.toLowerCase());
		Consumer<String> d = x -> System.out.print(x.toUpperCase());
		
		c.andThen(d).accept(i.get());

		System.out.println();
		
		System.out.println(Stream.of("green", "yellow", "blue").max((s1, s2) -> s1.compareTo(s2)).filter(s -> s.endsWith("n")));//.orElse("yellow"));
		
		YearMonth y1 = YearMonth.now();
		YearMonth y2 = YearMonth.of(2016, Month.FEBRUARY);
		
		System.out.println(y1.minus(Period.ofMonths(4)).getMonthValue());


		System.out.println(y2.until(y1, ChronoUnit.MONTHS));
		Integer num = 7;
		
//		System.out.println(MyEnum.X + MyEnum.X.letter() + MyEnum.X.word());
//		System.out.println(MyEnum.X.toString() + MyEnum.X.letter() + MyEnum.X.word());
//		String bool = "1";
//		System.out.print(bool != "1" ? "true" : "false");
		
		SortedSet<Subtester> set = new TreeSet<>();
		set.add(new Subtester(15));
		set.add(new Subtester(10));
		set.add(new Subtester(25));
		set.add(new Subtester(10));
		System.out.println(set.first() + ", " + set.size());
		
		//Stream.of("a", "b", "c").findFirst().forEach();
		StringBuilder b = new StringBuilder("Wellcome everybody");
		StringJoiner joiner = new StringJoiner(" ", "H", "?");
		b.replace(0, 7, "elcome");
		// "elcomee everybody"
		b.setCharAt(7, '!');
		// "elcomee!everybody"
		joiner.add("ello and");
		// "Hello and?"
		joiner.add(b);
		// "Hello and elcomee!everybody?"
		System.out.println(joiner.toString());
		
		new Tester().call(args);
		
//		String v = null;
//		try {
//			System.out.print(v.length());
//		} catch(Exception e) {
//		System.out.print(v);
//		}
//		finally {
//			v = "String";
//			System.out.print(v.length());
//			
//			System.out.println(Optional.ofNullable("").get().length());
//			
//			
//		}

//		ByteArrayOutputStream b1 = new ByteArrayOutputStream(10);
//		b1.write(100);
//		System.out.println(b1.size());
//		//System.out.println(b1.length());
//		Tester t = new Tester();
//		Subtester s = new Subtester();
//		System.out.print(Tester.FOO);
//		//System.out.print((Tester)Subtester.print());
//		System.out.print(t.FOO);
//		System.out.print(s.FOO);
//		
		Short y = 6;
		int z = 7;
		go(y);
		go(z);
		String str = "";
		boolean bb = str == null | str.isEmpty();
		if (bb) {
			System.out.print("Wow! " + bb);
		}
	}
	@Override
	public void method1() {
		// TODO Auto-generated method stub
		
	}
	
}
