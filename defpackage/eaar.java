package defpackage;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eaar {
    public static final eaar a = new eaar(eaan.a, eaaj.a);
    public final eaan b;
    public final eaaj c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eaar(eaan eaanVar, eaaj eaajVar) {
        eaanVar.getClass();
        this.b = eaanVar;
        this.c = eaajVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static eaar c(evqz evqzVar) throws evtj {
        long j;
        String strX;
        eaam eaamVar;
        int iK = evqzVar.k();
        if (iK > 1) {
            throw new evtj(a.e(iK, "Unsupported version: ", ". Current version is: 1"));
        }
        evqzVar.k();
        int iE = evqzVar.e(evqzVar.n());
        evrr evrrVar = evrr.a;
        evuq evuqVar = evuq.a;
        eaaj eaajVar = (eaaj) evsn.parseFrom(eaaj.a, evqzVar, evrr.a);
        evqzVar.A(iE);
        byte[] bArrF = evqzVar.F();
        eaal eaalVar = new eaal();
        try {
            eaalVar.a.setInput(bArrF);
            try {
                evqz evqzVarK = evqz.K(new eaak(eaalVar));
                eaan eaanVar = eaan.a;
                int iJ = evqzVarK.j();
                if (iJ < 0) {
                    throw new evtj("Negative number of flags");
                }
                ekii ekiiVar = new ekii(ekno.a);
                long j2 = 0;
                for (int i = 0; i < iJ; i++) {
                    long jR = evqzVarK.r();
                    int i2 = (int) jR;
                    long j3 = jR >>> 3;
                    if (j3 == 0) {
                        j = 0;
                        strX = evqzVarK.x();
                    } else {
                        long j4 = j3 + j2;
                        if (j4 > 2305843009213693951L) {
                            throw new evtj("Flag name larger than max size");
                        }
                        j = j4;
                        strX = null;
                    }
                    int i3 = i2 & 7;
                    if (i3 == 0 || i3 == 1) {
                        eaamVar = new eaam(j, strX, i3, 0L, null);
                    } else if (i3 == 2) {
                        eaamVar = new eaam(j, strX, i3, evqzVarK.r(), null);
                    } else if (i3 == 3) {
                        eaamVar = new eaam(j, strX, i3, Double.doubleToRawLongBits(evqzVarK.b()), null);
                    } else if (i3 == 4) {
                        eaamVar = new eaam(j, strX, i3, 0L, evqzVarK.x());
                    } else {
                        if (i3 != 5) {
                            throw new evtj("Unrecognized flag type " + i3);
                        }
                        eaamVar = new eaam(j, strX, i3, 0L, evqzVarK.F());
                    }
                    eaam eaamVar2 = eaamVar;
                    long j5 = eaamVar2.a;
                    if (j5 != 0) {
                        j2 = j5;
                    }
                    ekiiVar.m(eaamVar2);
                }
                eaan eaanVar2 = new eaan(ekiiVar.g());
                eaalVar.close();
                return new eaar(eaanVar2, eaajVar);
            } finally {
                eaalVar.a.reset();
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return this.c.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eaan b() {
        ekgp ekgpVarB;
        long j;
        eaaj eaajVar = this.c;
        if (eaajVar.f.size() <= 0) {
            return this.b;
        }
        eaan eaanVar = this.b;
        Collection<dzzz> collectionValues = DesugarCollections.unmodifiableMap(eaajVar.f).values();
        int i = 0;
        if (collectionValues == null) {
            ekgpVarB = ekoj.a;
        } else {
            ekgi ekgiVar = new ekgi();
            for (dzzz dzzzVar : collectionValues) {
                int i2 = dzzzVar.c;
                int iA = dzzy.a(i2);
                if (iA == 0) {
                    throw null;
                }
                int i3 = iA - 1;
                if (i3 == 0) {
                    ekgiVar.i(dzzzVar.e, Long.valueOf(i2 == 1 ? ((Long) dzzzVar.d).longValue() : 0L));
                } else if (i3 == 1) {
                    ekgiVar.i(dzzzVar.e, Boolean.valueOf(i2 == 2 ? ((Boolean) dzzzVar.d).booleanValue() : false));
                } else if (i3 == 2) {
                    ekgiVar.i(dzzzVar.e, Double.valueOf(i2 == 3 ? ((Double) dzzzVar.d).doubleValue() : 0.0d));
                } else if (i3 == 3) {
                    ekgiVar.i(dzzzVar.e, i2 == 4 ? (String) dzzzVar.d : "");
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(dzzzVar.e)));
                    }
                    ekgiVar.i(dzzzVar.e, (i2 == 5 ? (evqs) dzzzVar.d : evqs.b).I());
                }
            }
            ekgpVarB = ekgiVar.b();
        }
        if (ekgpVarB.isEmpty()) {
            return eaanVar;
        }
        HashMap map = new HashMap(ekgpVarB);
        ekii ekiiVar = new ekii(ekno.a);
        ekqg ekqgVarListIterator = eaanVar.b.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            eaam eaamVar = (eaam) ekqgVarListIterator.next();
            Object objRemove = map.remove(eaamVar.c());
            if (objRemove == null) {
                ekiiVar.m(eaamVar);
            } else if (objRemove instanceof String) {
                ekiiVar.m(new eaam(eaamVar.a, eaamVar.b, 4, 0L, objRemove));
            } else if (objRemove instanceof byte[]) {
                ekiiVar.m(new eaam(eaamVar.a, eaamVar.b, 5, 0L, objRemove));
            } else if (objRemove instanceof Boolean) {
                ekiiVar.m(new eaam(eaamVar.a, eaamVar.b, ((Boolean) objRemove).booleanValue() ? 1 : 0, 0L, null));
            } else if (objRemove instanceof Long) {
                ekiiVar.m(new eaam(eaamVar.a, eaamVar.b, 2, ((Long) objRemove).longValue(), null));
            } else {
                if (!(objRemove instanceof Double)) {
                    throw new IllegalStateException("Cannot serialize override for existing flag " + eaamVar.c() + ": " + objRemove.toString());
                }
                ekiiVar.m(new eaam(eaamVar.a, eaamVar.b, 3, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null));
            }
        }
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            int length = str.length();
            if (length > 19 || length == 0) {
                j = 0;
            } else {
                long jCharAt = str.charAt(i) - '0';
                if (jCharAt >= 1 && jCharAt <= 9) {
                    int i4 = 1;
                    while (true) {
                        if (i4 < length) {
                            int iCharAt = str.charAt(i4) - '0';
                            if (((iCharAt < 0 ? 1 : i) | (iCharAt > 9 ? 1 : 0)) != 0) {
                                break;
                            }
                            jCharAt = (jCharAt * 10) + iCharAt;
                            i4++;
                            i = 0;
                        } else {
                            if (jCharAt < 0 || jCharAt > 2305843009213693951L) {
                                break;
                            }
                            j = jCharAt;
                        }
                    }
                    j = 0;
                }
            }
            String str2 = j == 0 ? str : null;
            if (obj instanceof String) {
                ekiiVar.m(new eaam(j, str2, 4, 0L, obj));
            } else if (obj instanceof byte[]) {
                ekiiVar.m(new eaam(j, str2, 5, 0L, obj));
            } else if (obj instanceof Boolean) {
                ekiiVar.m(new eaam(j, str2, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
            } else if (obj instanceof Long) {
                ekiiVar.m(new eaam(j, str2, 2, ((Long) obj).longValue(), null));
            } else {
                if (!(obj instanceof Double)) {
                    throw new IllegalStateException("Cannot serialize override " + str + ": " + String.valueOf(obj));
                }
                ekiiVar.m(new eaam(j, str2, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
            }
            i = 0;
        }
        return new eaan(ekiiVar.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evqs d() {
        return this.c.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        return this.c.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String f() {
        return this.c.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Map g() {
        eaaj eaajVar = this.c;
        if (eaajVar.f.size() == 0) {
            return null;
        }
        return DesugarCollections.unmodifiableMap(eaajVar.f);
    }
}
