package j$.util.concurrent;

import j$.nio.file.B;
import j$.util.Map;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* loaded from: classes9.dex */
public interface ConcurrentMap<K, V> extends Map<K, V> {

    /* renamed from: j$.util.concurrent.ConcurrentMap$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.concurrent.ConcurrentMap */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Object $default$compute(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
            loop0: while (true) {
                Object objPutIfAbsent = concurrentMap.get(obj);
                while (true) {
                    Object objApply = biFunction.apply(obj, objPutIfAbsent);
                    if (objApply != null) {
                        if (objPutIfAbsent == null) {
                            objPutIfAbsent = concurrentMap.putIfAbsent(obj, objApply);
                            if (objPutIfAbsent == null) {
                                break loop0;
                            }
                        } else if (concurrentMap.replace(obj, objPutIfAbsent, objApply)) {
                            break;
                        }
                    } else if (objPutIfAbsent == null || concurrentMap.remove(obj, objPutIfAbsent)) {
                        return null;
                    }
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.concurrent.ConcurrentMap */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$computeIfAbsent(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Function function) {
            Object objApply;
            function.getClass();
            Object obj2 = concurrentMap.get(obj);
            if (obj2 != null || (objApply = function.apply(obj)) == null) {
                return obj2;
            }
            Object objPutIfAbsent = concurrentMap.putIfAbsent(obj, objApply);
            return objPutIfAbsent == null ? objApply : objPutIfAbsent;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.concurrent.ConcurrentMap */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$computeIfPresent(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
            Object objApply;
            biFunction.getClass();
            while (true) {
                Object obj2 = concurrentMap.get(obj);
                if (obj2 == null) {
                    return null;
                }
                objApply = biFunction.apply(obj, obj2);
                if (objApply == null) {
                    if (concurrentMap.remove(obj, obj2)) {
                        break;
                    }
                } else if (concurrentMap.replace(obj, obj2, objApply)) {
                    break;
                }
            }
            return objApply;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void $default$forEach(java.util.concurrent.ConcurrentMap concurrentMap, BiConsumer biConsumer) {
            biConsumer.getClass();
            for (Map.Entry<K, V> entry : concurrentMap.entrySet()) {
                try {
                    biConsumer.accept(entry.getKey(), entry.getValue());
                } catch (IllegalStateException unused) {
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Object $default$getOrDefault(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Object obj2) {
            Object obj3 = concurrentMap.get(obj);
            return obj3 != null ? obj3 : obj2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.concurrent.ConcurrentMap */
        /* JADX WARN: Multi-variable type inference failed */
        public static Object $default$merge(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Object obj2, BiFunction biFunction) {
            biFunction.getClass();
            obj2.getClass();
            while (true) {
                Object objPutIfAbsent = concurrentMap.get(obj);
                while (objPutIfAbsent == null) {
                    objPutIfAbsent = concurrentMap.putIfAbsent(obj, obj2);
                    if (objPutIfAbsent == null) {
                        return obj2;
                    }
                }
                Object objApply = biFunction.apply(objPutIfAbsent, obj2);
                if (objApply != null) {
                    if (concurrentMap.replace(obj, objPutIfAbsent, objApply)) {
                        return objApply;
                    }
                } else if (concurrentMap.remove(obj, objPutIfAbsent)) {
                    return null;
                }
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void $default$replaceAll(java.util.concurrent.ConcurrentMap concurrentMap, BiFunction biFunction) {
            biFunction.getClass();
            B b = new B(1, concurrentMap, biFunction);
            if (concurrentMap instanceof ConcurrentMap) {
                ((ConcurrentMap) concurrentMap).forEach(b);
            } else {
                $default$forEach(concurrentMap, b);
            }
        }
    }

    /* renamed from: j$.util.concurrent.ConcurrentMap$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.concurrent.ConcurrentMap) A[WRAPPED] j$.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.concurrent.ConcurrentMap:0x0004: CHECK_CAST (j$.util.concurrent.ConcurrentMap) (r1v0 java.util.concurrent.ConcurrentMap))
          (r2v0 java.lang.Object)
          (r3v0 java.util.function.Function)
         INTERFACE call: j$.util.concurrent.ConcurrentMap.computeIfAbsent(java.lang.Object, java.util.function.Function):java.lang.Object A[MD:(K, java.util.function.Function<? super K, ? extends V>):V (m), WRAPPED]) : (wrap:java.lang.Object:0x000b: INVOKE (r1v0 java.util.concurrent.ConcurrentMap), (r2v0 java.lang.Object), (r3v0 java.util.function.Function) STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$computeIfAbsent(java.util.concurrent.ConcurrentMap, java.lang.Object, java.util.function.Function):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.util.function.Function):java.lang.Object (m), WRAPPED]) */
        public static /* synthetic */ Object computeIfAbsent(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Function function) {
            return concurrentMap instanceof ConcurrentMap ? ((ConcurrentMap) concurrentMap).computeIfAbsent(obj, function) : CC.$default$computeIfAbsent(concurrentMap, obj, function);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.concurrent.ConcurrentMap) A[WRAPPED] j$.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.concurrent.ConcurrentMap:0x0004: CHECK_CAST (j$.util.concurrent.ConcurrentMap) (r1v0 java.util.concurrent.ConcurrentMap))
          (r2v0 java.lang.Object)
          (r3v0 java.util.function.BiFunction)
         INTERFACE call: j$.util.concurrent.ConcurrentMap.computeIfPresent(java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(K, java.util.function.BiFunction<? super K, ? super V, ? extends V>):V (m), WRAPPED]) : (wrap:java.lang.Object:0x000b: INVOKE (r1v0 java.util.concurrent.ConcurrentMap), (r2v0 java.lang.Object), (r3v0 java.util.function.BiFunction) STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$computeIfPresent(java.util.concurrent.ConcurrentMap, java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.util.function.BiFunction):java.lang.Object (m), WRAPPED]) */
        public static /* synthetic */ Object computeIfPresent(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, BiFunction biFunction) {
            return concurrentMap instanceof ConcurrentMap ? ((ConcurrentMap) concurrentMap).computeIfPresent(obj, biFunction) : CC.$default$computeIfPresent(concurrentMap, obj, biFunction);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.concurrent.ConcurrentMap) A[WRAPPED] j$.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.concurrent.ConcurrentMap:0x0004: CHECK_CAST (j$.util.concurrent.ConcurrentMap) (r1v0 java.util.concurrent.ConcurrentMap))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
         INTERFACE call: j$.util.concurrent.ConcurrentMap.getOrDefault(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.lang.Object, V):V (m), WRAPPED]) : (wrap:java.lang.Object:0x000b: INVOKE (r1v0 java.util.concurrent.ConcurrentMap), (r2v0 java.lang.Object), (r3v0 java.lang.Object) STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$getOrDefault(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object):java.lang.Object (m), WRAPPED]) */
        public static /* synthetic */ Object getOrDefault(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Object obj2) {
            return concurrentMap instanceof ConcurrentMap ? ((ConcurrentMap) concurrentMap).getOrDefault(obj, obj2) : CC.$default$getOrDefault(concurrentMap, obj, obj2);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.concurrent.ConcurrentMap) A[WRAPPED] j$.util.concurrent.ConcurrentMap) != false) ? (wrap:java.lang.Object:0x0006: INVOKE 
          (wrap:j$.util.concurrent.ConcurrentMap:0x0004: CHECK_CAST (j$.util.concurrent.ConcurrentMap) (r1v0 java.util.concurrent.ConcurrentMap))
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
          (r4v0 java.util.function.BiFunction)
         INTERFACE call: j$.util.concurrent.ConcurrentMap.merge(java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(K, V, java.util.function.BiFunction<? super V, ? super V, ? extends V>):V (m), WRAPPED]) : (wrap:java.lang.Object:0x000b: INVOKE 
          (r1v0 java.util.concurrent.ConcurrentMap)
          (r2v0 java.lang.Object)
          (r3v0 java.lang.Object)
          (r4v0 java.util.function.BiFunction)
         STATIC call: j$.util.concurrent.ConcurrentMap.-CC.$default$merge(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object A[MD:(java.util.concurrent.ConcurrentMap, java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object (m), WRAPPED]) */
        public static /* synthetic */ Object merge(java.util.concurrent.ConcurrentMap concurrentMap, Object obj, Object obj2, BiFunction biFunction) {
            return concurrentMap instanceof ConcurrentMap ? ((ConcurrentMap) concurrentMap).merge(obj, obj2, biFunction) : CC.$default$merge(concurrentMap, obj, obj2, biFunction);
        }
    }

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    V compute(K k, BiFunction<? super K, ? super V, ? extends V> biFunction);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    V computeIfAbsent(K k, Function<? super K, ? extends V> function);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    V computeIfPresent(K k, BiFunction<? super K, ? super V, ? extends V> biFunction);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    void forEach(BiConsumer<? super K, ? super V> biConsumer);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    V getOrDefault(Object obj, V v);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    V merge(K k, V v, BiFunction<? super V, ? super V, ? extends V> biFunction);

    @Override // java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction);
}
