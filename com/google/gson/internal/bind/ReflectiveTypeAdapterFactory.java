package com.google.gson.internal.bind;

import com.google.gson.internal.Excluder;
import defpackage.a;
import defpackage.esxv;
import defpackage.esxw;
import defpackage.esyd;
import defpackage.esyk;
import defpackage.esyv;
import defpackage.esyw;
import defpackage.esyx;
import defpackage.esyy;
import defpackage.esyz;
import defpackage.eszu;
import defpackage.etaa;
import defpackage.etar;
import defpackage.etat;
import defpackage.etbg;
import defpackage.etbh;
import defpackage.etbj;
import defpackage.etbk;
import defpackage.etbl;
import defpackage.etbm;
import defpackage.etbp;
import defpackage.etcv;
import defpackage.etcz;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ReflectiveTypeAdapterFactory implements esyw {
    private final eszu a;
    private final Excluder b;
    private final JsonAdapterAnnotationTypeAdapterFactory c;
    private final List d;
    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReflectiveTypeAdapterFactory(eszu eszuVar, int i, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.a = eszuVar;
        this.e = i;
        this.b = excluder;
        this.c = jsonAdapterAnnotationTypeAdapterFactory;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.reflect.AccessibleObject */
    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Object obj, AccessibleObject accessibleObject) {
        if (true == Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!etar.a(accessibleObject, obj)) {
            throw new esyk(etcv.e(accessibleObject, true).concat(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:125:0x0227 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f5  */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final etbl c(esyd esydVar, etcz etczVar, Class cls, boolean z, boolean z2) throws SecurityException {
        boolean z3;
        ?? r30;
        Method method;
        boolean z4;
        esyz esyzVar;
        ?? r13;
        boolean z5;
        List listSingletonList;
        esyy esyyVar;
        int i;
        boolean z6;
        int i2;
        Field field;
        etcz etczVar2;
        esyd esydVar2;
        esyv esyvVarB;
        etbj etbjVar;
        String name;
        if (cls.isInterface()) {
            return etbl.a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        etcz etczVar3 = etczVar;
        boolean z7 = z;
        Class cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int i3 = 3;
            boolean z8 = true;
            boolean z9 = false;
            if (cls2 == cls || declaredFields.length <= 0) {
                z3 = z7;
            } else {
                int iB = etar.b(this.d);
                if (iB == 4) {
                    throw new esyk("ReflectionAccessFilter does not permit using reflection for " + String.valueOf(cls2) + " (supertype of " + String.valueOf(cls) + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z3 = iB == 3;
            }
            int length = declaredFields.length;
            int i4 = 0;
            while (i4 < length) {
                Field field2 = declaredFields[i4];
                boolean zE = e(field2, z8);
                boolean zE2 = e(field2, z9);
                if (zE) {
                    if (z2) {
                        r30 = 0;
                        method = null;
                        z4 = zE2;
                    } else if (Modifier.isStatic(field2.getModifiers())) {
                        z4 = z9 ? 1 : 0;
                        r30 = 0;
                        method = null;
                    } else {
                        r30 = 0;
                        Method methodB = etcv.a.b(cls2, field2);
                        if (!z3) {
                            etcv.g(methodB);
                        }
                        if (methodB.getAnnotation(esyz.class) != null && field2.getAnnotation(esyz.class) == null) {
                            throw new esyk("@SerializedName on " + etcv.e(methodB, z9) + " is not supported");
                        }
                        z4 = zE2;
                        method = methodB;
                    }
                    if (!z3 && method == null) {
                        etcv.g(field2);
                    }
                    Type typeE = etaa.e(etczVar3.b, cls2, field2.getGenericType());
                    esyzVar = (esyz) field2.getAnnotation(esyz.class);
                    if (esyzVar != null) {
                        int i5 = this.e;
                        if (i5 == 0) {
                            throw r30;
                        }
                        int i6 = i5 - 1;
                        if (i6 == 0) {
                            name = field2.getName();
                        } else if (i6 == z8) {
                            name = esxw.b(field2.getName());
                        } else if (i6 == 2) {
                            name = esxw.b(esxw.a(field2.getName(), ' '));
                        } else if (i6 == i3) {
                            name = esxw.a(field2.getName(), '_').toUpperCase(Locale.ENGLISH);
                        } else {
                            if (i6 != 4) {
                                throw r30;
                            }
                            name = esxw.a(field2.getName(), '_').toLowerCase(Locale.ENGLISH);
                        }
                        listSingletonList = Collections.singletonList(name);
                    } else {
                        String strA = esyzVar.a();
                        String[] strArrB = esyzVar.b();
                        int length2 = strArrB.length;
                        if (length2 == 0) {
                            listSingletonList = Collections.singletonList(strA);
                        } else {
                            ArrayList arrayList = new ArrayList(length2 + 1);
                            arrayList.add(strA);
                            Collections.addAll(arrayList, strArrB);
                            r13 = arrayList;
                            z5 = 0;
                            String str = (String) r13.get(z5);
                            etcz etczVar4 = new etcz(typeE);
                            Class cls3 = etczVar4.a;
                            boolean z10 = ((cls3 instanceof Class) && cls3.isPrimitive()) ? true : z5;
                            int modifiers = field2.getModifiers();
                            boolean z11 = (Modifier.isStatic(modifiers) || !Modifier.isFinal(modifiers)) ? z5 : true;
                            esyyVar = (esyy) field2.getAnnotation(esyy.class);
                            if (esyyVar == null) {
                                i = length;
                                field = field2;
                                etczVar2 = etczVar4;
                                i2 = i4;
                                z6 = z5;
                                esydVar2 = esydVar;
                                esyvVarB = this.c.b(this.a, esydVar2, etczVar2, esyyVar, false);
                            } else {
                                i = length;
                                z6 = z5;
                                i2 = i4;
                                field = field2;
                                etczVar2 = etczVar4;
                                esydVar2 = esydVar;
                                esyvVarB = r30;
                            }
                            esyv esyvVarA = esyvVarB != null ? esydVar2.a(etczVar2) : esyvVarB;
                            etbh etbhVar = new etbh(str, field, z3, method, (zE || esyvVarB != null) ? esyvVarA : new etbp(esydVar2, esyvVarA, etczVar2.b), esyvVarA, z10, z11);
                            Field field3 = field;
                            if (z4) {
                                for (String str2 : r13) {
                                    etbj etbjVar2 = (etbj) linkedHashMap.put(str2, etbhVar);
                                    if (etbjVar2 != null) {
                                        throw d(cls, str2, etbjVar2.h, field3);
                                    }
                                }
                            }
                            if (zE && (etbjVar = (etbj) linkedHashMap2.put(str, etbhVar)) != null) {
                                throw d(cls, str, etbjVar.h, field3);
                            }
                        }
                    }
                    r13 = listSingletonList;
                    z5 = z9;
                    String str3 = (String) r13.get(z5);
                    etcz etczVar42 = new etcz(typeE);
                    Class cls32 = etczVar42.a;
                    if (cls32 instanceof Class) {
                        int modifiers2 = field2.getModifiers();
                        if (Modifier.isStatic(modifiers2)) {
                            esyyVar = (esyy) field2.getAnnotation(esyy.class);
                            if (esyyVar == null) {
                            }
                            if (esyvVarB != null) {
                            }
                            if (zE) {
                                etbh etbhVar2 = new etbh(str3, field, z3, method, (zE || esyvVarB != null) ? esyvVarA : new etbp(esydVar2, esyvVarA, etczVar2.b), esyvVarA, z10, z11);
                                Field field32 = field;
                                if (z4) {
                                }
                                if (zE) {
                                    continue;
                                }
                            }
                        }
                    }
                } else if (zE2) {
                    zE2 = z8;
                    if (z2) {
                    }
                    if (!z3) {
                        etcv.g(field2);
                    }
                    Type typeE2 = etaa.e(etczVar3.b, cls2, field2.getGenericType());
                    esyzVar = (esyz) field2.getAnnotation(esyz.class);
                    if (esyzVar != null) {
                    }
                    r13 = listSingletonList;
                    z5 = z9;
                    String str32 = (String) r13.get(z5);
                    etcz etczVar422 = new etcz(typeE2);
                    Class cls322 = etczVar422.a;
                    if (cls322 instanceof Class) {
                    }
                } else {
                    i = length;
                    z6 = z9 ? 1 : 0;
                    i2 = i4;
                }
                i4 = i2 + 1;
                length = i;
                z9 = z6;
                i3 = 3;
                z8 = true;
            }
            etczVar3 = new etcz(etaa.e(etczVar3.b, cls2, cls2.getGenericSuperclass()));
            cls2 = etczVar3.a;
            z7 = z3;
        }
        return new etbl(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static IllegalArgumentException d(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + etcv.d(field) + " and " + etcv.d(field2) + "\nSee " + etat.a("duplicate-fields"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean e(Field field, boolean z) {
        Excluder excluder = this.b;
        int i = excluder.c;
        if ((field.getModifiers() & 136) != 0) {
            return false;
        }
        double d = excluder.b;
        if (field.isSynthetic()) {
            return false;
        }
        if (excluder.d) {
            esyx esyxVar = (esyx) field.getAnnotation(esyx.class);
            if (esyxVar == null) {
                return false;
            }
            if (z) {
                if (!esyxVar.b()) {
                    return false;
                }
            } else if (!esyxVar.a()) {
                return false;
            }
        }
        if (excluder.c(field.getType(), z)) {
            return false;
        }
        List list = z ? excluder.e : excluder.f;
        if (list.isEmpty()) {
            return true;
        }
        field.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((esxv) it.next()).b()) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esyw
    public final esyv a(esyd esydVar, etcz etczVar) {
        Class cls = etczVar.a;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        if (etcv.h(cls)) {
            return new etbg();
        }
        int iB = etar.b(this.d);
        if (iB == 4) {
            throw new esyk(a.I(cls, "ReflectionAccessFilter does not permit using reflection for ", ". Register a TypeAdapter for this type or adjust the access filter."));
        }
        boolean z = iB == 3;
        return etcv.a.c(cls) ? new etbm(cls, c(esydVar, etczVar, cls, z, true), z) : new etbk(this.a.a(etczVar, true), c(esydVar, etczVar, cls, z, false));
    }
}
