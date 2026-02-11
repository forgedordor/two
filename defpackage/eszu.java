package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eszu {
    private final Map a;
    private final List b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eszu(Map map, List list) {
        this.a = map;
        this.b = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object b(Constructor constructor) {
        try {
            return constructor.newInstance(null);
        } catch (IllegalAccessException e) {
            throw etcv.b(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(a.a(etcv.c(constructor), "Failed to invoke constructor '", "' with no args"), e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(a.a(etcv.c(constructor), "Failed to invoke constructor '", "' with no args"), e3.getCause());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String c(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(String.valueOf(cls.getName()));
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + etat.a("r8-abstract-class");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final etan a(etcz etczVar, boolean z) throws NoSuchMethodException, SecurityException {
        etan etanVar;
        final String str;
        Map map = this.a;
        final Type type = etczVar.b;
        final esyf esyfVar = (esyf) map.get(type);
        if (esyfVar != null) {
            return new etan() { // from class: esza
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.etan
                public final Object a() {
                    return esyfVar.a();
                }
            };
        }
        final Class cls = etczVar.a;
        final esyf esyfVar2 = (esyf) map.get(cls);
        if (esyfVar2 != null) {
            return new etan() { // from class: eszk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.etan
                public final Object a() {
                    return esyfVar2.a();
                }
            };
        }
        etan etanVar2 = null;
        etan etanVar3 = EnumSet.class.isAssignableFrom(cls) ? new etan() { // from class: eszb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.etan
            public final Object a() {
                Type type2 = type;
                if (!(type2 instanceof ParameterizedType)) {
                    throw new esyk("Invalid EnumSet type: ".concat(String.valueOf(type2.toString())));
                }
                Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                if (type3 instanceof Class) {
                    return EnumSet.noneOf((Class) type3);
                }
                throw new esyk("Invalid EnumSet type: ".concat(String.valueOf(type2.toString())));
            }
        } : cls == EnumMap.class ? new etan() { // from class: eszc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.etan
            public final Object a() {
                Type type2 = type;
                if (!(type2 instanceof ParameterizedType)) {
                    throw new esyk("Invalid EnumMap type: ".concat(String.valueOf(type2.toString())));
                }
                Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                if (type3 instanceof Class) {
                    return new EnumMap((Class) type3);
                }
                throw new esyk("Invalid EnumMap type: ".concat(String.valueOf(type2.toString())));
            }
        } : null;
        if (etanVar3 != null) {
            return etanVar3;
        }
        int iB = etar.b(this.b);
        if (Modifier.isAbstract(cls.getModifiers())) {
            etanVar = null;
        } else {
            try {
                final Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                if (iB != 1 && (!etar.a(declaredConstructor, null) || (iB == 4 && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                    final String strI = a.I(cls, "Unable to invoke no-args constructor of ", "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                    etanVar = new etan() { // from class: eszi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.etan
                        public final Object a() {
                            throw new esyk(strI);
                        }
                    };
                } else if (iB == 1) {
                    etcs etcsVar = etcv.a;
                    try {
                        declaredConstructor.setAccessible(true);
                        str = null;
                    } catch (Exception e) {
                        str = "Failed making constructor '" + etcv.c(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage() + etcv.f(e);
                    }
                    if (str != null) {
                        etanVar = new etan() { // from class: eszj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.etan
                            public final Object a() {
                                throw new esyk(str);
                            }
                        };
                    } else {
                        iB = 1;
                        etanVar = new etan() { // from class: eszl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.etan
                            public final Object a() {
                                return eszu.b(declaredConstructor);
                            }
                        };
                    }
                } else {
                    etanVar = new etan() { // from class: eszl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.etan
                        public final Object a() {
                            return eszu.b(declaredConstructor);
                        }
                    };
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        if (etanVar != null) {
            return etanVar;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            if (cls.isAssignableFrom(ArrayList.class)) {
                etanVar2 = new etan() { // from class: eszp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new ArrayList();
                    }
                };
            } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
                etanVar2 = new etan() { // from class: eszq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new LinkedHashSet();
                    }
                };
            } else if (cls.isAssignableFrom(TreeSet.class)) {
                etanVar2 = new etan() { // from class: eszr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new TreeSet();
                    }
                };
            } else if (cls.isAssignableFrom(ArrayDeque.class)) {
                etanVar2 = new etan() { // from class: eszs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new ArrayDeque();
                    }
                };
            }
        } else if (Map.class.isAssignableFrom(cls)) {
            if (cls.isAssignableFrom(etal.class)) {
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    if (actualTypeArguments.length != 0 && etaa.a(actualTypeArguments[0]) == String.class) {
                    }
                }
                etanVar2 = new etan() { // from class: eszd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new etal();
                    }
                };
            } else if (cls.isAssignableFrom(LinkedHashMap.class)) {
                etanVar2 = new etan() { // from class: esze
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new LinkedHashMap();
                    }
                };
            } else if (cls.isAssignableFrom(TreeMap.class)) {
                etanVar2 = new etan() { // from class: eszf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new TreeMap();
                    }
                };
            } else if (cls.isAssignableFrom(ConcurrentHashMap.class)) {
                etanVar2 = new etan() { // from class: eszg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new ConcurrentHashMap();
                    }
                };
            } else if (cls.isAssignableFrom(ConcurrentSkipListMap.class)) {
                etanVar2 = new etan() { // from class: eszh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.etan
                    public final Object a() {
                        return new ConcurrentSkipListMap();
                    }
                };
            }
        }
        if (etanVar2 != null) {
            return etanVar2;
        }
        final String strC = c(cls);
        if (strC != null) {
            return new etan() { // from class: eszm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.etan
                public final Object a() {
                    throw new esyk(strC);
                }
            };
        }
        if (!z) {
            final String strI2 = a.I(cls, "Unable to create instance of ", "; Register an InstanceCreator or a TypeAdapter for this type.");
            return new etan() { // from class: eszn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.etan
                public final Object a() {
                    throw new esyk(strI2);
                }
            };
        }
        if (iB == 1) {
            return new etan() { // from class: eszt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.etan
                public final Object a() {
                    Class cls2 = cls;
                    try {
                        return etay.c.a(cls2);
                    } catch (Exception e2) {
                        throw new RuntimeException(a.I(cls2, "Unable to create instance of ", ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."), e2);
                    }
                }
            };
        }
        final String strI3 = a.I(cls, "Unable to create instance of ", "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
        return new etan() { // from class: eszo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.etan
            public final Object a() {
                throw new esyk(strI3);
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a.toString();
    }
}
