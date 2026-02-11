package j$.util;

import j$.util.concurrent.ConcurrentMap;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: classes9.dex */
public interface Map<K, V> {

    /* renamed from: j$.util.Map$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] (LINE:1) j$.util.Map) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.Map:0x0004: CHECK_CAST (j$.util.Map) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
          (r4v0 java.util.function.BiFunction)
         INTERFACE call: j$.util.Map.merge(java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(K, V, java.util.function.BiFunction<? super V, ? super V, ? extends V>):V (m), WRAPPED]) : (wrap:java.lang.Object:?: TERNARY null = ((wrap:boolean:0x000b: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] java.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0011: INVOKE 
          (wrap:java.util.concurrent.ConcurrentMap:0x000f: CHECK_CAST (java.util.concurrent.ConcurrentMap) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
          (r4v0 java.util.function.BiFunction)
         STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$merge(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object (m), WRAPPED]) : (wrap:java.lang.Object:0x0016: INVOKE (r1v0 java.util.Map), (r2v0 java.lang.Object), (r3v0 java.lang.Object), (r4v0 java.util.function.BiFunction) STATIC call: j$.util.Map.-CC.$default$merge(java.util.Map, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(java.util.Map, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object (m), WRAPPED])) */
        /* JADX DEBUG: Class process forced to load method for inline: j$.util.concurrent.ConcurrentMap.-CC.$default$merge(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static /* synthetic */ Object a(java.util.Map map, Object obj, Object obj2, BiFunction biFunction) {
            return map instanceof Map ? ((Map) map).merge(obj, obj2, biFunction) : map instanceof ConcurrentMap ? ConcurrentMap.CC.$default$merge((java.util.concurrent.ConcurrentMap) map, obj, obj2, biFunction) : CC.$default$merge(map, obj, obj2, biFunction);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] j$.util.Map) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.Map:0x0004: CHECK_CAST (j$.util.Map) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.util.function.Function)
         INTERFACE call: j$.util.Map.computeIfAbsent(java.lang.Object, java.util.function.Function):java.lang.Object A[MD:(K, java.util.function.Function<? super K, ? extends V>):V (m), WRAPPED]) : (wrap:java.lang.Object:?: TERNARY null = ((wrap:boolean:0x000b: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] java.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0011: INVOKE 
          (wrap:java.util.concurrent.ConcurrentMap:0x000f: CHECK_CAST (java.util.concurrent.ConcurrentMap) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.util.function.Function)
         STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$computeIfAbsent(java.util.concurrent.ConcurrentMap, java.lang.Object, java.util.function.Function):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.util.function.Function):java.lang.Object (m), WRAPPED]) : (wrap:java.lang.Object:0x0016: INVOKE (r1v0 java.util.Map), (r2v0 java.lang.Object), (r3v0 java.util.function.Function) STATIC call: j$.util.Map.-CC.$default$computeIfAbsent(java.util.Map, java.lang.Object, java.util.function.Function):java.lang.Object A[MD:(java.util.Map, java.lang.Object, java.util.function.Function):java.lang.Object (m), WRAPPED])) */
        public static /* synthetic */ Object computeIfAbsent(java.util.Map map, Object obj, Function function) {
            return map instanceof Map ? ((Map) map).computeIfAbsent(obj, function) : map instanceof java.util.concurrent.ConcurrentMap ? ConcurrentMap.CC.$default$computeIfAbsent((java.util.concurrent.ConcurrentMap) map, obj, function) : CC.$default$computeIfAbsent(map, obj, function);
        }

        public static /* synthetic */ void forEach(java.util.Map map, BiConsumer biConsumer) {
            if (map instanceof Map) {
                ((Map) map).forEach(biConsumer);
            } else if (map instanceof java.util.concurrent.ConcurrentMap) {
                ConcurrentMap.CC.$default$forEach((java.util.concurrent.ConcurrentMap) map, biConsumer);
            } else {
                CC.$default$forEach(map, biConsumer);
            }
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] j$.util.Map) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.Map:0x0004: CHECK_CAST (j$.util.Map) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
         INTERFACE call: j$.util.Map.getOrDefault(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.lang.Object, V):V (m), WRAPPED]) : (wrap:java.lang.Object:?: TERNARY null = ((wrap:boolean:0x000b: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] java.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0011: INVOKE 
          (wrap:java.util.concurrent.ConcurrentMap:0x000f: CHECK_CAST (java.util.concurrent.ConcurrentMap) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
         STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$getOrDefault(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object):java.lang.Object (m), WRAPPED]) : (wrap:java.lang.Object:0x0016: INVOKE (r1v0 java.util.Map), (r2v0 java.lang.Object), (r3v0 java.lang.Object) STATIC call: j$.util.Map.-CC.$default$getOrDefault(java.util.Map, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.util.Map, java.lang.Object, java.lang.Object):java.lang.Object (m), WRAPPED])) */
        public static /* synthetic */ Object getOrDefault(java.util.Map map, Object obj, Object obj2) {
            return map instanceof Map ? ((Map) map).getOrDefault(obj, obj2) : map instanceof java.util.concurrent.ConcurrentMap ? ConcurrentMap.CC.$default$getOrDefault((java.util.concurrent.ConcurrentMap) map, obj, obj2) : CC.$default$getOrDefault(map, obj, obj2);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] j$.util.Map) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.Map:0x0004: CHECK_CAST (j$.util.Map) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
         INTERFACE call: j$.util.Map.putIfAbsent(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (m), WRAPPED]) : (wrap:java.lang.Object:0x000b: INVOKE (r1v0 java.util.Map), (r2v0 java.lang.Object), (r3v0 java.lang.Object) STATIC call: j$.util.Map.-CC.$default$putIfAbsent(java.util.Map, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.util.Map, java.lang.Object, java.lang.Object):java.lang.Object (m), WRAPPED]) */
        public static /* synthetic */ Object putIfAbsent(java.util.Map map, Object obj, Object obj2) {
            return map instanceof Map ? ((Map) map).putIfAbsent(obj, obj2) : CC.$default$putIfAbsent(map, obj, obj2);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Map) A[WRAPPED] j$.util.Map) != false) ? (wrap:boolean:0x0006: INVOKE 
          (wrap:j$.util.Map:0x0004: CHECK_CAST (j$.util.Map) (r1v0 java.util.Map))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
         INTERFACE call: j$.util.Map.remove(java.lang.Object, java.lang.Object):boolean A[MD:(java.lang.Object, java.lang.Object):boolean (m), WRAPPED]) : (wrap:boolean:0x000b: INVOKE (r1v0 java.util.Map), (r2v0 java.lang.Object), (r3v0 java.lang.Object) STATIC call: j$.util.Map.-CC.$default$remove(java.util.Map, java.lang.Object, java.lang.Object):boolean A[MD:(java.util.Map, java.lang.Object, java.lang.Object):boolean (m), WRAPPED]) */
        public static /* synthetic */ boolean remove(java.util.Map map, Object obj, Object obj2) {
            return map instanceof Map ? ((Map) map).remove(obj, obj2) : CC.$default$remove(map, obj, obj2);
        }

        public static /* synthetic */ void replaceAll(java.util.Map map, BiFunction biFunction) {
            if (map instanceof Map) {
                ((Map) map).replaceAll(biFunction);
            } else if (map instanceof java.util.concurrent.ConcurrentMap) {
                ConcurrentMap.CC.$default$replaceAll((java.util.concurrent.ConcurrentMap) map, biFunction);
            } else {
                CC.$default$replaceAll(map, biFunction);
            }
        }
    }

    V compute(K k, BiFunction<? super K, ? super V, ? extends V> biFunction);

    V computeIfAbsent(K k, Function<? super K, ? extends V> function);

    V computeIfPresent(K k, BiFunction<? super K, ? super V, ? extends V> biFunction);

    void forEach(BiConsumer<? super K, ? super V> biConsumer);

    V getOrDefault(Object obj, V v);

    V merge(K k, V v, BiFunction<? super V, ? super V, ? extends V> biFunction);

    V putIfAbsent(K k, V v);

    boolean remove(Object obj, Object obj2);

    V replace(K k, V v);

    boolean replace(K k, V v, V v2);

    void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction);

    /* renamed from: j$.util.Map$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$compute(java.util.Map map, Object obj, BiFunction biFunction) {
            biFunction.getClass();
            Object obj2 = map.get(obj);
            Object objApply = biFunction.apply(obj, obj2);
            if (objApply != null) {
                map.put(obj, objApply);
                return objApply;
            }
            if (obj2 == null && !map.containsKey(obj)) {
                return null;
            }
            map.remove(obj);
            return null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$computeIfAbsent(java.util.Map map, Object obj, Function function) {
            Object objApply;
            function.getClass();
            Object obj2 = map.get(obj);
            if (obj2 != null || (objApply = function.apply(obj)) == null) {
                return obj2;
            }
            map.put(obj, objApply);
            return objApply;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$computeIfPresent(java.util.Map map, Object obj, BiFunction biFunction) {
            biFunction.getClass();
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                Object objApply = biFunction.apply(obj, obj2);
                if (objApply != null) {
                    map.put(obj, objApply);
                    return objApply;
                }
                map.remove(obj);
            }
            return null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void $default$forEach(java.util.Map map, BiConsumer biConsumer) {
            biConsumer.getClass();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                try {
                    biConsumer.accept(entry.getKey(), entry.getValue());
                } catch (IllegalStateException e) {
                    throw new ConcurrentModificationException(e);
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Object $default$getOrDefault(java.util.Map map, Object obj, Object obj2) {
            Object obj3 = map.get(obj);
            return (obj3 != null || map.containsKey(obj)) ? obj3 : obj2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$merge(java.util.Map map, Object obj, Object obj2, BiFunction biFunction) {
            biFunction.getClass();
            obj2.getClass();
            Object obj3 = map.get(obj);
            if (obj3 != null) {
                obj2 = biFunction.apply(obj3, obj2);
            }
            if (obj2 == null) {
                map.remove(obj);
                return obj2;
            }
            map.put(obj, obj2);
            return obj2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Object $default$putIfAbsent(java.util.Map map, Object obj, Object obj2) {
            Object obj3 = map.get(obj);
            return obj3 == null ? map.put(obj, obj2) : obj3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static boolean $default$remove(java.util.Map map, Object obj, Object obj2) {
            Object obj3 = map.get(obj);
            if (!Objects.equals(obj3, obj2)) {
                return false;
            }
            if (obj3 == null && !map.containsKey(obj)) {
                return false;
            }
            map.remove(obj);
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static boolean $default$replace(java.util.Map map, Object obj, Object obj2, Object obj3) {
            Object obj4 = map.get(obj);
            if (!Objects.equals(obj4, obj2)) {
                return false;
            }
            if (obj4 == null && !map.containsKey(obj)) {
                return false;
            }
            map.put(obj, obj3);
            return true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.util.Map$Entry */
        /* JADX WARN: Multi-variable type inference failed */
        public static void $default$replaceAll(java.util.Map map, BiFunction biFunction) {
            biFunction.getClass();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                try {
                    try {
                        entry.setValue(biFunction.apply(entry.getKey(), entry.getValue()));
                    } catch (IllegalStateException e) {
                        throw new ConcurrentModificationException(e);
                    }
                } catch (IllegalStateException e2) {
                    throw new ConcurrentModificationException(e2);
                }
            }
        }

        public static Object $default$replace(java.util.Map map, Object obj, Object obj2) {
            Object obj3 = map.get(obj);
            return (obj3 != null || map.containsKey(obj)) ? map.put(obj, obj2) : obj3;
        }
    }
}
