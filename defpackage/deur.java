package defpackage;

import com.google.android.gms.wearable.Asset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deur {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static denz a(deuq deuqVar) {
        denz denzVar = new denz();
        for (deva devaVar : deuqVar.a.b) {
            List list = deuqVar.b;
            String str = devaVar.c;
            deuz deuzVar = devaVar.d;
            if (deuzVar == null) {
                deuzVar = deuz.a;
            }
            d(list, denzVar, str, deuzVar);
        }
        return denzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static deuq b(denz denzVar) {
        ArrayList arrayList = new ArrayList();
        deus deusVar = (deus) devb.a.createBuilder();
        TreeSet treeSet = new TreeSet(denzVar.f());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object objD = denzVar.d(str);
            deut deutVar = (deut) deva.a.createBuilder();
            deutVar.copyOnWrite();
            deva devaVar = (deva) deutVar.instance;
            str.getClass();
            devaVar.b |= 1;
            devaVar.c = str;
            deuz deuzVarC = c(arrayList, objD);
            deutVar.copyOnWrite();
            deva devaVar2 = (deva) deutVar.instance;
            deuzVarC.getClass();
            devaVar2.d = deuzVarC;
            devaVar2.b |= 2;
            arrayList2.add((deva) deutVar.build());
        }
        deusVar.copyOnWrite();
        devb devbVar = (devb) deusVar.instance;
        evtg evtgVar = devbVar.b;
        if (!evtgVar.c()) {
            devbVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(arrayList2, devbVar.b);
        return new deuq((devb) deusVar.build(), arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03aa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static deuz c(List list, Object obj) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        deuu deuuVar = (deuu) deuz.a.createBuilder();
        deuuVar.copyOnWrite();
        deuz deuzVar = (deuz) deuuVar.instance;
        deuzVar.c = 1;
        deuzVar.b |= 1;
        if (obj == null) {
            deuuVar.copyOnWrite();
            deuz deuzVar2 = (deuz) deuuVar.instance;
            deuzVar2.c = 14;
            deuzVar2.b |= 1;
            return (deuz) deuuVar.build();
        }
        deux deuxVar = (deux) deuy.a.createBuilder();
        if (obj instanceof String) {
            deuuVar.copyOnWrite();
            deuz deuzVar3 = (deuz) deuuVar.instance;
            deuzVar3.c = 2;
            deuzVar3.b |= 1;
            deuxVar.copyOnWrite();
            deuy deuyVar = (deuy) deuxVar.instance;
            deuyVar.b |= 2;
            deuyVar.d = (String) obj;
        } else if (obj instanceof Integer) {
            deuuVar.copyOnWrite();
            deuz deuzVar4 = (deuz) deuuVar.instance;
            deuzVar4.c = 6;
            deuzVar4.b |= 1;
            int iIntValue = ((Integer) obj).intValue();
            deuxVar.copyOnWrite();
            deuy deuyVar2 = (deuy) deuxVar.instance;
            deuyVar2.b |= 32;
            deuyVar2.h = iIntValue;
        } else if (obj instanceof Long) {
            deuuVar.copyOnWrite();
            deuz deuzVar5 = (deuz) deuuVar.instance;
            deuzVar5.c = 5;
            deuzVar5.b |= 1;
            long jLongValue = ((Long) obj).longValue();
            deuxVar.copyOnWrite();
            deuy deuyVar3 = (deuy) deuxVar.instance;
            deuyVar3.b |= 16;
            deuyVar3.g = jLongValue;
        } else if (obj instanceof Double) {
            deuuVar.copyOnWrite();
            deuz deuzVar6 = (deuz) deuuVar.instance;
            deuzVar6.c = 3;
            deuzVar6.b |= 1;
            double dDoubleValue = ((Double) obj).doubleValue();
            deuxVar.copyOnWrite();
            deuy deuyVar4 = (deuy) deuxVar.instance;
            deuyVar4.b |= 4;
            deuyVar4.e = dDoubleValue;
        } else if (obj instanceof Float) {
            deuuVar.copyOnWrite();
            deuz deuzVar7 = (deuz) deuuVar.instance;
            deuzVar7.c = 4;
            deuzVar7.b |= 1;
            float fFloatValue = ((Float) obj).floatValue();
            deuxVar.copyOnWrite();
            deuy deuyVar5 = (deuy) deuxVar.instance;
            deuyVar5.b |= 8;
            deuyVar5.f = fFloatValue;
        } else if (obj instanceof Boolean) {
            deuuVar.copyOnWrite();
            deuz deuzVar8 = (deuz) deuuVar.instance;
            deuzVar8.c = 8;
            deuzVar8.b |= 1;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            deuxVar.copyOnWrite();
            deuy deuyVar6 = (deuy) deuxVar.instance;
            deuyVar6.b |= 128;
            deuyVar6.j = zBooleanValue;
        } else if (obj instanceof Byte) {
            deuuVar.copyOnWrite();
            deuz deuzVar9 = (deuz) deuuVar.instance;
            deuzVar9.c = 7;
            deuzVar9.b |= 1;
            byte bByteValue = ((Byte) obj).byteValue();
            deuxVar.copyOnWrite();
            deuy deuyVar7 = (deuy) deuxVar.instance;
            deuyVar7.b |= 64;
            deuyVar7.i = bByteValue;
        } else if (obj instanceof byte[]) {
            deuuVar.copyOnWrite();
            deuz deuzVar10 = (deuz) deuuVar.instance;
            deuzVar10.c = 1;
            deuzVar10.b |= 1;
            evqs evqsVarX = evqs.x((byte[]) obj);
            deuxVar.copyOnWrite();
            deuy deuyVar8 = (deuy) deuxVar.instance;
            deuyVar8.b |= 1;
            deuyVar8.c = evqsVarX;
        } else if (obj instanceof String[]) {
            deuuVar.copyOnWrite();
            deuz deuzVar11 = (deuz) deuuVar.instance;
            deuzVar11.c = 11;
            deuzVar11.b |= 1;
            List listAsList = Arrays.asList((String[]) obj);
            deuxVar.copyOnWrite();
            deuy deuyVar9 = (deuy) deuxVar.instance;
            evtg evtgVar = deuyVar9.m;
            if (!evtgVar.c()) {
                deuyVar9.m = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(listAsList, deuyVar9.m);
        } else {
            int i = 0;
            if (obj instanceof long[]) {
                deuuVar.copyOnWrite();
                deuz deuzVar12 = (deuz) deuuVar.instance;
                deuzVar12.c = 12;
                deuzVar12.b |= 1;
                long[] jArr = (long[]) obj;
                int length = jArr.length;
                List eongVar = length == 0 ? Collections.EMPTY_LIST : new eong(jArr, 0, length);
                deuxVar.copyOnWrite();
                deuy deuyVar10 = (deuy) deuxVar.instance;
                evta evtaVar = deuyVar10.n;
                if (!evtaVar.c()) {
                    deuyVar10.n = evsn.mutableCopy(evtaVar);
                }
                evpz.addAll(eongVar, deuyVar10.n);
            } else if (obj instanceof float[]) {
                deuuVar.copyOnWrite();
                deuz deuzVar13 = (deuz) deuuVar.instance;
                deuzVar13.c = 15;
                deuzVar13.b |= 1;
                float[] fArr = (float[]) obj;
                int length2 = fArr.length;
                List eomxVar = length2 == 0 ? Collections.EMPTY_LIST : new eomx(fArr, 0, length2);
                deuxVar.copyOnWrite();
                deuy deuyVar11 = (deuy) deuxVar.instance;
                evsw evswVar = deuyVar11.o;
                if (!evswVar.c()) {
                    deuyVar11.o = evsn.mutableCopy(evswVar);
                }
                evpz.addAll(eomxVar, deuyVar11.o);
            } else if (obj instanceof Asset) {
                deuuVar.copyOnWrite();
                deuz deuzVar14 = (deuz) deuuVar.instance;
                deuzVar14.c = 13;
                deuzVar14.b = 1 | deuzVar14.b;
                list.add((Asset) obj);
                int size = list.size() - 1;
                deuxVar.copyOnWrite();
                deuy deuyVar12 = (deuy) deuxVar.instance;
                deuyVar12.b |= 256;
                deuyVar12.p = size;
            } else if (obj instanceof denz) {
                deuuVar.copyOnWrite();
                deuz deuzVar15 = (deuz) deuuVar.instance;
                deuzVar15.c = 9;
                deuzVar15.b |= 1;
                denz denzVar = (denz) obj;
                TreeSet treeSet = new TreeSet(denzVar.f());
                deva[] devaVarArr = new deva[treeSet.size()];
                Iterator it = treeSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    deut deutVar = (deut) deva.a.createBuilder();
                    deutVar.copyOnWrite();
                    deva devaVar = (deva) deutVar.instance;
                    str.getClass();
                    devaVar.b |= 1;
                    devaVar.c = str;
                    deuz deuzVarC = c(list, denzVar.d(str));
                    deutVar.copyOnWrite();
                    deva devaVar2 = (deva) deutVar.instance;
                    deuzVarC.getClass();
                    devaVar2.d = deuzVarC;
                    devaVar2.b |= 2;
                    devaVarArr[i] = (deva) deutVar.build();
                    i++;
                }
                List listAsList2 = Arrays.asList(devaVarArr);
                deuxVar.copyOnWrite();
                deuy deuyVar13 = (deuy) deuxVar.instance;
                evtg evtgVar2 = deuyVar13.k;
                if (!evtgVar2.c()) {
                    deuyVar13.k = evsn.mutableCopy(evtgVar2);
                }
                evpz.addAll(listAsList2, deuyVar13.k);
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new RuntimeException("newFieldValueFromValue: unexpected value ".concat(String.valueOf(obj.getClass().getSimpleName())));
                }
                deuuVar.copyOnWrite();
                deuz deuzVar16 = (deuz) deuuVar.instance;
                deuzVar16.c = 10;
                deuzVar16.b |= 1;
                ArrayList arrayList = (ArrayList) obj;
                int size2 = arrayList.size();
                Object obj2 = null;
                int i2 = 14;
                while (i < size2) {
                    Object obj3 = arrayList.get(i);
                    deuz deuzVarC2 = c(list, obj3);
                    int i3 = deuzVarC2.c;
                    int iA5 = deuw.a(i3);
                    if ((iA5 == 0 || iA5 != 14) && (((iA = deuw.a(i3)) == 0 || iA != 2) && (((iA2 = deuw.a(i3)) == 0 || iA2 != 6) && ((iA3 = deuw.a(i3)) == 0 || iA3 != 9)))) {
                        throw new IllegalArgumentException("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a ".concat(String.valueOf(String.valueOf(obj3.getClass()))));
                    }
                    if (i2 != 14) {
                        iA4 = deuw.a(i3);
                        if (iA4 == 0) {
                            iA4 = 1;
                        }
                        if (iA4 != i2) {
                            throw new IllegalArgumentException("ArrayList elements must all be of the sameclass, but this one contains a " + String.valueOf(obj2.getClass()) + " and a " + String.valueOf(obj3.getClass()));
                        }
                    } else {
                        int iA6 = deuw.a(i3);
                        if (iA6 != 0 && iA6 == 14) {
                            i2 = 14;
                            iA4 = deuw.a(i3);
                            if (iA4 == 0) {
                            }
                            if (iA4 != i2) {
                            }
                        } else {
                            int iA7 = deuw.a(i3);
                            if (iA7 == 0) {
                                iA7 = 1;
                            }
                            i2 = iA7;
                            obj2 = obj3;
                        }
                    }
                    deuxVar.copyOnWrite();
                    deuy deuyVar14 = (deuy) deuxVar.instance;
                    deuzVarC2.getClass();
                    evtg evtgVar3 = deuyVar14.l;
                    if (!evtgVar3.c()) {
                        deuyVar14.l = evsn.mutableCopy(evtgVar3);
                    }
                    deuyVar14.l.add(deuzVarC2);
                    i++;
                }
            }
        }
        deuuVar.copyOnWrite();
        deuz deuzVar17 = (deuz) deuuVar.instance;
        deuy deuyVar15 = (deuy) deuxVar.build();
        deuyVar15.getClass();
        deuzVar17.d = deuyVar15;
        deuzVar17.b |= 2;
        return (deuz) deuuVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void d(List list, denz denzVar, String str, deuz deuzVar) {
        int i;
        int iA;
        int iA2;
        int iA3;
        int iA4 = deuw.a(deuzVar.c);
        if (iA4 == 0) {
            iA4 = 1;
        }
        if (iA4 == 14) {
            denzVar.n(str, null);
            return;
        }
        deuy deuyVar = deuzVar.d;
        if (deuyVar == null) {
            deuyVar = deuy.a;
        }
        if (iA4 == 1) {
            denzVar.j(str, deuyVar.c.I());
            return;
        }
        if (iA4 == 11) {
            denzVar.a.put(str, (String[]) deuyVar.m.toArray(new String[0]));
            return;
        }
        if (iA4 == 12) {
            denzVar.a.put(str, eonh.e(deuyVar.n));
            return;
        }
        if (iA4 == 15) {
            Object[] array = deuyVar.o.toArray();
            int length = array.length;
            float[] fArr = new float[length];
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = array[i2];
                obj.getClass();
                fArr[i2] = ((Number) obj).floatValue();
            }
            denzVar.a.put(str, fArr);
            return;
        }
        if (iA4 == 2) {
            denzVar.n(str, deuyVar.d);
            return;
        }
        if (iA4 == 3) {
            denzVar.a.put(str, Double.valueOf(deuyVar.e));
            return;
        }
        if (iA4 == 4) {
            denzVar.a.put(str, Float.valueOf(deuyVar.f));
            return;
        }
        if (iA4 == 5) {
            denzVar.m(str, deuyVar.g);
            return;
        }
        if (iA4 == 6) {
            denzVar.l(str, deuyVar.h);
            return;
        }
        if (iA4 == 7) {
            denzVar.i(str, (byte) deuyVar.i);
            return;
        }
        if (iA4 == 8) {
            denzVar.h(str, deuyVar.j);
            return;
        }
        if (iA4 == 13) {
            denzVar.g(str, (Asset) list.get((int) deuyVar.p));
            return;
        }
        if (iA4 == 9) {
            denz denzVar2 = new denz();
            for (deva devaVar : deuyVar.k) {
                try {
                    String str2 = devaVar.c;
                    deuz deuzVar2 = devaVar.d;
                    if (deuzVar2 == null) {
                        deuzVar2 = deuz.a;
                    }
                    d(list, denzVar2, str2, deuzVar2);
                } catch (RuntimeException e) {
                    throw new RuntimeException("DataBundle parse error for: ".concat(String.valueOf(str)), e);
                }
            }
            denzVar.a.put(str, denzVar2);
            return;
        }
        if (iA4 != 10) {
            throw new RuntimeException("populateBundle: unexpected type ".concat(Integer.toString(iA4)));
        }
        do {
            int iA5 = 14;
            for (deuz deuzVar3 : deuyVar.l) {
                if (iA5 == 14) {
                    i = deuzVar3.c;
                    int iA6 = deuw.a(i);
                    if ((iA6 == 0 || iA6 != 9) && (((iA = deuw.a(i)) == 0 || iA != 2) && ((iA2 = deuw.a(i)) == 0 || iA2 != 6))) {
                        iA3 = deuw.a(i);
                        if (iA3 == 0) {
                            break;
                        }
                    } else {
                        iA5 = deuw.a(i);
                        if (iA5 == 0) {
                            iA5 = 1;
                        }
                    }
                } else {
                    int iA7 = deuw.a(deuzVar3.c);
                    if (iA7 == 0) {
                        iA7 = 1;
                    }
                    if (iA7 != iA5) {
                        String string = Integer.toString(iA5);
                        int iA8 = deuw.a(deuzVar3.c);
                        throw new IllegalArgumentException("The ArrayList elements should all be the same type, but ArrayList with key " + str + " contains items of type " + string + " and " + Integer.toString(iA8 != 0 ? iA8 : 1));
                    }
                }
            }
            ArrayList arrayList = new ArrayList(deuyVar.l.size());
            for (deuz deuzVar4 : deuyVar.l) {
                int iA9 = deuw.a(deuzVar4.c);
                if (iA9 != 0 && iA9 == 14) {
                    arrayList.add(null);
                } else if (iA5 == 9) {
                    denz denzVar3 = new denz();
                    deuy deuyVar2 = deuzVar4.d;
                    if (deuyVar2 == null) {
                        deuyVar2 = deuy.a;
                    }
                    for (deva devaVar2 : deuyVar2.k) {
                        String str3 = devaVar2.c;
                        deuz deuzVar5 = devaVar2.d;
                        if (deuzVar5 == null) {
                            deuzVar5 = deuz.a;
                        }
                        d(list, denzVar3, str3, deuzVar5);
                    }
                    arrayList.add(denzVar3);
                } else if (iA5 == 2) {
                    deuy deuyVar3 = deuzVar4.d;
                    if (deuyVar3 == null) {
                        deuyVar3 = deuy.a;
                    }
                    arrayList.add(deuyVar3.d);
                } else {
                    if (iA5 != 6) {
                        throw new IllegalArgumentException("Unexpected typeOfArrayList: ".concat(Integer.toString(iA5)));
                    }
                    deuy deuyVar4 = deuzVar4.d;
                    if (deuyVar4 == null) {
                        deuyVar4 = deuy.a;
                    }
                    arrayList.add(Integer.valueOf(deuyVar4.h));
                }
            }
            if (iA5 == 14) {
                denzVar.o(str, arrayList);
                return;
            }
            if (iA5 == 9) {
                denzVar.k(str, arrayList);
                return;
            } else if (iA5 == 2) {
                denzVar.o(str, arrayList);
                return;
            } else {
                if (iA5 != 6) {
                    throw new IllegalStateException("Unexpected typeOfArrayList: ".concat(Integer.toString(iA5)));
                }
                denzVar.a.put(str, arrayList);
                return;
            }
        } while (iA3 == 14);
        int iA10 = deuw.a(i);
        throw new IllegalArgumentException(a.n(str, Integer.toString(iA10 != 0 ? iA10 : 1), "Unexpected TypedValue type: ", " for key "));
    }
}
