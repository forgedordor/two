package defpackage;

import androidx.lifecycle.OnLifecycleEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lvq {
    public static final lvq a = new lvq();
    private static final Map c = new HashMap();
    public static final Map b = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private lvq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final luu b(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            objNewInstance.getClass();
            return (luu) objNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean c(Class cls) {
        return cls != null && lvi.class.isAssignableFrom(cls);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v14, resolved type: java.lang.Class<?> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5 A[PHI: r0
      0x00f5: PHI (r0v7 java.util.ArrayList) = (r0v5 java.util.ArrayList), (r0v13 java.util.ArrayList) binds: [B:44:0x00d9, B:48:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Constructor declaredConstructor;
        Class superclass;
        Iterator itA;
        Integer num = (Integer) c.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r3 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r3 != null ? r3.getName() : "";
                name.getClass();
                if (name.length() != 0) {
                    canonicalName.getClass();
                    canonicalName = canonicalName.substring(name.length() + 1);
                    canonicalName.getClass();
                }
                canonicalName.getClass();
                String strConcat = fdgn.q(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    strConcat = name + '.' + strConcat;
                }
                Class<?> cls2 = Class.forName(strConcat);
                cls2.getClass();
                declaredConstructor = cls2.getDeclaredConstructor(cls);
                if (!declaredConstructor.isAccessible()) {
                    declaredConstructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                declaredConstructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            if (declaredConstructor != null) {
                b.put(cls, fcva.b(declaredConstructor));
            } else {
                lul lulVar = lul.a;
                Map map = lulVar.b;
                Boolean bool = (Boolean) map.get(cls);
                if (bool == null) {
                    Method[] methodArrC = lulVar.c(cls);
                    for (Method method : methodArrC) {
                        if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                            lulVar.a(cls, methodArrC);
                            break;
                        }
                    }
                    map.put(cls, false);
                    superclass = cls.getSuperclass();
                    if (c(superclass)) {
                    }
                } else if (!bool.booleanValue()) {
                    superclass = cls.getSuperclass();
                    if (c(superclass)) {
                        itA = fdbd.a(cls.getInterfaces());
                        while (true) {
                            if (!itA.hasNext()) {
                            }
                        }
                    } else {
                        superclass.getClass();
                        if (a(superclass) != 1) {
                            Object obj = b.get(superclass);
                            obj.getClass();
                            arrayList = new ArrayList((Collection) obj);
                            itA = fdbd.a(cls.getInterfaces());
                            while (true) {
                                if (!itA.hasNext()) {
                                    Class cls3 = (Class) itA.next();
                                    if (c(cls3)) {
                                        cls3.getClass();
                                        if (a(cls3) == 1) {
                                            break;
                                        }
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        Object obj2 = b.get(cls3);
                                        obj2.getClass();
                                        arrayList.addAll((Collection) obj2);
                                    }
                                } else if (arrayList != null) {
                                    b.put(cls, arrayList);
                                }
                            }
                        }
                    }
                }
            }
            i = 2;
        }
        c.put(cls, Integer.valueOf(i));
        return i;
    }
}
