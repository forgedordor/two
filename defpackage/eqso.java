package defpackage;

import j$.util.DesugarCollections;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqso implements erej {
    public final erml a;
    private final List b;
    private final erep c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqso(erml ermlVar, List list, erep erepVar) throws GeneralSecurityException {
        this.a = ermlVar;
        this.b = list;
        this.c = erepVar;
        if (eqyz.a.a()) {
            HashSet hashSet = new HashSet();
            for (ermk ermkVar : ermlVar.c) {
                if (hashSet.contains(Integer.valueOf(ermkVar.e))) {
                    throw new GeneralSecurityException("KeyID " + ermkVar.e + " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                }
                hashSet.add(Integer.valueOf(ermkVar.e));
            }
            if (!hashSet.contains(Integer.valueOf(ermlVar.b))) {
                throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final eqso d(erml ermlVar) throws GeneralSecurityException {
        i(ermlVar);
        return new eqso(ermlVar, l(ermlVar), erep.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static final eqso f(byte[] bArr) throws GeneralSecurityException {
        try {
            evrr evrrVar = evrr.a;
            evuq evuqVar = evuq.a;
            erml ermlVar = (erml) evsn.parseFrom(erml.a, bArr, evrr.a);
            j(ermlVar);
            return d(ermlVar);
        } catch (evtj unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ermk g(eqsg eqsgVar, eqsi eqsiVar, int i) throws GeneralSecurityException {
        int i2;
        erfv erfvVar = (erfv) erfb.a.c(eqsgVar, erfv.class, eqsy.a);
        Integer num = erfvVar.e;
        if (num != null && num.intValue() != i) {
            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
        }
        if (eqsi.a.equals(eqsiVar)) {
            i2 = 3;
        } else if (eqsi.b.equals(eqsiVar)) {
            i2 = 4;
        } else {
            if (!eqsi.c.equals(eqsiVar)) {
                throw new IllegalStateException("Unknown key status");
            }
            i2 = 5;
        }
        ermj ermjVar = (ermj) ermk.a.createBuilder();
        ermc ermcVar = (ermc) erme.a.createBuilder();
        String str = erfvVar.a;
        ermcVar.copyOnWrite();
        erme ermeVar = (erme) ermcVar.instance;
        str.getClass();
        ermeVar.b = str;
        evqs evqsVar = erfvVar.c;
        ermcVar.copyOnWrite();
        erme ermeVar2 = (erme) ermcVar.instance;
        evqsVar.getClass();
        ermeVar2.c = evqsVar;
        int i3 = erfvVar.f;
        ermcVar.copyOnWrite();
        ((erme) ermcVar.instance).d = ermd.a(i3);
        ermjVar.copyOnWrite();
        ermk ermkVar = (ermk) ermjVar.instance;
        erme ermeVar3 = (erme) ermcVar.build();
        ermeVar3.getClass();
        ermkVar.c = ermeVar3;
        ermkVar.b |= 1;
        ermjVar.copyOnWrite();
        ((ermk) ermjVar.instance).d = ermf.a(i2);
        ermjVar.copyOnWrite();
        ((ermk) ermjVar.instance).e = i;
        ermy ermyVar = erfvVar.d;
        ermjVar.copyOnWrite();
        ((ermk) ermjVar.instance).f = ermyVar.a();
        return (ermk) ermjVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(erml ermlVar) throws GeneralSecurityException {
        if (ermlVar == null || ermlVar.c.size() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(erml ermlVar) throws GeneralSecurityException {
        String str;
        for (ermk ermkVar : ermlVar.c) {
            erme ermeVar = ermkVar.c;
            if (ermeVar == null) {
                ermeVar = erme.a;
            }
            int iB = ermd.b(ermeVar.d);
            if (iB == 0 || iB != 2) {
                erme ermeVar2 = ermkVar.c;
                int iB2 = ermd.b((ermeVar2 == null ? erme.a : ermeVar2).d);
                if (iB2 == 0 || iB2 != 3) {
                    if (ermeVar2 == null) {
                        ermeVar2 = erme.a;
                    }
                    int iB3 = ermd.b(ermeVar2.d);
                    if (iB3 == 0 || iB3 != 4) {
                    }
                }
            }
            erme ermeVar3 = ermkVar.c;
            int iB4 = ermd.b((ermeVar3 == null ? erme.a : ermeVar3).d);
            if (iB4 != 0) {
                str = iB4 != 2 ? iB4 != 3 ? iB4 != 4 ? iB4 != 5 ? iB4 != 6 ? "UNRECOGNIZED" : "REMOTE" : "ASYMMETRIC_PUBLIC" : "ASYMMETRIC_PRIVATE" : "SYMMETRIC" : "UNKNOWN_KEYMATERIAL";
            }
            if (ermeVar3 == null) {
                ermeVar3 = erme.a;
            }
            throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", str, ermeVar3.b));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eqsg k(ermk ermkVar) throws GeneralSecurityException {
        int i = ermkVar.e;
        ermy ermyVarB = ermy.b(ermkVar.f);
        if (ermyVarB == null) {
            ermyVarB = ermy.UNRECOGNIZED;
        }
        Integer numValueOf = ermyVarB == ermy.RAW ? null : Integer.valueOf(i);
        erme ermeVar = ermkVar.c;
        if (ermeVar == null) {
            ermeVar = erme.a;
        }
        String str = ermeVar.b;
        erme ermeVar2 = ermkVar.c;
        evqs evqsVar = (ermeVar2 == null ? erme.a : ermeVar2).c;
        if (ermeVar2 == null) {
            ermeVar2 = erme.a;
        }
        int iB = ermd.b(ermeVar2.d);
        if (iB == 0) {
            iB = 1;
        }
        ermy ermyVarB2 = ermy.b(ermkVar.f);
        if (ermyVarB2 == null) {
            ermyVarB2 = ermy.UNRECOGNIZED;
        }
        erfv erfvVarA = erfv.a(str, evqsVar, iB, ermyVarB2, numValueOf);
        erfb erfbVar = erfb.a;
        return !((erge) erfbVar.b.get()).b.containsKey(new ergc(erfvVarA.getClass(), erfvVarA.b)) ? new eren(erfvVarA) : erfbVar.a(erfvVarA, eqsy.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List l(erml ermlVar) throws GeneralSecurityException {
        ArrayList arrayList = new ArrayList(ermlVar.c.size());
        for (ermk ermkVar : ermlVar.c) {
            int i = ermkVar.e;
            try {
                eqsg eqsgVarK = k(ermkVar);
                int iB = ermf.b(ermkVar.d);
                boolean z = true;
                if (iB == 0) {
                    iB = 1;
                }
                eqsi eqsiVarM = m(iB);
                if (i != ermlVar.b) {
                    z = false;
                }
                arrayList.add(new eqsn(eqsgVarK, eqsiVarM, i, z));
            } catch (GeneralSecurityException e) {
                if (eqyz.a.a()) {
                    throw new GeneralSecurityException("Parsing of a single key failed (maybe wrong status?) and Tink is configured via validateKeysetsOnParsing to reject such keysets.", e);
                }
                arrayList.add(null);
            }
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eqsi m(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 1) {
            return eqsi.a;
        }
        if (i2 == 2) {
            return eqsi.b;
        }
        if (i2 == 3) {
            return eqsi.c;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.erej
    public final int a() {
        return this.b.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eqsn b(int i) {
        if (i >= 0 && i < a()) {
            List list = this.b;
            if (list.get(i) != null) {
                return (eqsn) list.get(i);
            }
            throw new IllegalStateException(a.e(i, "Keyset-Entry at position ", " has wrong status or key parsing failed"));
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + " for keyset of size " + a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eqsn c() {
        for (eqsn eqsnVar : this.b) {
            if (eqsnVar != null && eqsnVar.d) {
                if (eqsnVar.b == eqsi.a) {
                    return eqsnVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eqso e() throws GeneralSecurityException {
        ermk ermkVarG;
        eqsn eqsnVar;
        erml ermlVar = this.a;
        if (ermlVar == null) {
            throw new GeneralSecurityException("cleartext keyset is not available");
        }
        ermi ermiVar = (ermi) erml.a.createBuilder();
        List<eqsn> list = this.b;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (eqsn eqsnVar2 : list) {
            if (eqsnVar2 != null) {
                Object obj = eqsnVar2.a;
                if (obj instanceof eqsu) {
                    eqsg eqsgVarC = ((eqsu) obj).c();
                    eqsi eqsiVar = eqsnVar2.b;
                    int i2 = eqsnVar2.c;
                    eqsnVar = new eqsn(eqsgVarC, eqsiVar, i2, eqsnVar2.d);
                    ermkVarG = g(eqsgVarC, eqsiVar, i2);
                } else {
                    ermk ermkVar = (ermk) ermlVar.c.get(i);
                    erme ermeVar = ermkVar.c;
                    if (ermeVar == null) {
                        ermeVar = erme.a;
                    }
                    int iB = ermd.b(ermeVar.d);
                    if (iB == 0 || iB != 4) {
                        throw new GeneralSecurityException("The keyset contains a non-private key");
                    }
                    String str = ermeVar.b;
                    evqs evqsVar = ermeVar.c;
                    int i3 = eqsx.a;
                    eqsh eqshVarB = erec.a.b(str);
                    if (!(eqshVarB instanceof erek)) {
                        throw new GeneralSecurityException("manager for key type " + str + " is not a PrivateKeyManager");
                    }
                    erme ermeVarE = ((erek) eqshVarB).e(evqsVar);
                    ermj ermjVar = (ermj) ermkVar.toBuilder();
                    ermjVar.copyOnWrite();
                    ermk ermkVar2 = (ermk) ermjVar.instance;
                    ermeVarE.getClass();
                    ermkVar2.c = ermeVarE;
                    boolean z = true;
                    ermkVar2.b |= 1;
                    ermkVarG = (ermk) ermjVar.build();
                    try {
                        eqsg eqsgVarK = k(ermkVarG);
                        int i4 = ermkVarG.e;
                        int iB2 = ermf.b(ermkVarG.d);
                        if (iB2 == 0) {
                            iB2 = 1;
                        }
                        eqsi eqsiVarM = m(iB2);
                        if (i4 != ermlVar.b) {
                            z = false;
                        }
                        eqsnVar = new eqsn(eqsgVarK, eqsiVarM, i4, z);
                    } catch (GeneralSecurityException unused) {
                        eqsnVar = null;
                    }
                }
            }
            ermiVar.a(ermkVarG);
            arrayList.add(eqsnVar);
            i++;
        }
        int i5 = this.a.b;
        ermiVar.copyOnWrite();
        ((erml) ermiVar.instance).b = i5;
        return new eqso((erml) ermiVar.build(), arrayList, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v6, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object h(eqsc eqscVar, Class cls) throws GeneralSecurityException {
        if (!(eqscVar instanceof ereb)) {
            throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
        }
        erml ermlVar = this.a;
        int i = eqtb.a;
        int i2 = ermlVar.b;
        int i3 = 0;
        boolean z = false;
        boolean z2 = true;
        for (ermk ermkVar : ermlVar.c) {
            int i4 = ermkVar.d;
            int iB = ermf.b(i4);
            if (iB != 0 && iB == 3) {
                if ((ermkVar.b & 1) == 0) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(ermkVar.e)));
                }
                ermy ermyVarB = ermy.b(ermkVar.f);
                if (ermyVarB == null) {
                    ermyVarB = ermy.UNRECOGNIZED;
                }
                if (ermyVarB == ermy.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(ermkVar.e)));
                }
                int iB2 = ermf.b(i4);
                if (iB2 != 0 && iB2 == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(ermkVar.e)));
                }
                if (ermkVar.e == i2) {
                    if (z) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                erme ermeVar = ermkVar.c;
                if (ermeVar == null) {
                    ermeVar = erme.a;
                }
                int iB3 = ermd.b(ermeVar.d);
                z2 &= iB3 != 0 && iB3 == 5;
                i3++;
            }
        }
        if (i3 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        for (int i5 = 0; i5 < a(); i5++) {
            if (this.b.get(i5) == null) {
                erme ermeVar2 = ((ermk) ermlVar.c.get(i5)).c;
                if (ermeVar2 == null) {
                    ermeVar2 = erme.a;
                }
                throw new GeneralSecurityException("Key parsing of key with index " + i5 + " and type_url " + ermeVar2.b + " failed, unable to get primitive");
            }
        }
        return ((ereb) eqscVar).a(this, this.c, cls);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return eqtb.a(this.a).toString();
    }
}
