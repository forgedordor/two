package defpackage;

import android.content.Context;
import android.util.Log;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhxi {
    public static final /* synthetic */ int a = 0;
    private static final ekrg b = ekrg.c("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence");
    private static final feav c = new feaz();
    private final Context d;
    private final dhub e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhxi(Context context, dhub dhubVar) {
        context.getClass();
        this.d = context;
        this.e = dhubVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final File f(dhnv dhnvVar) {
        String str = dhnvVar.b;
        String str2 = "moirai_persephone_scar";
        if (!fdbq.f(str, "")) {
            str2 = String.format("%s_%s", Arrays.copyOf(new Object[]{"moirai_persephone_scar", str}, 2));
            str2.getClass();
        }
        return this.d.getFileStreamPath(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhnv dhnvVar, fcxy fcxyVar) throws Throwable {
        dhxe dhxeVar;
        feav feavVar;
        if (fcxyVar instanceof dhxe) {
            dhxeVar = (dhxe) fcxyVar;
            int i = dhxeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxeVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxeVar = new dhxe(this, fcxyVar);
            }
        }
        Object obj = dhxeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhxeVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = c;
            dhxeVar.d = dhnvVar;
            dhxeVar.e = (feaz) feavVar;
            dhxeVar.c = 1;
            if (feavVar.b(dhxeVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = dhxeVar.e;
            dhnv dhnvVar2 = dhxeVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            dhnvVar = dhnvVar2;
        }
        try {
            File fileF = f(dhnvVar);
            lby.c(fileF, new File(String.valueOf(fileF.getPath()).concat(".new")), new File(String.valueOf(fileF.getPath()).concat(".bak")));
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(dhnv dhnvVar, fcxy fcxyVar) {
        fdap fdapVar = new fdap() { // from class: dhxd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                InputStream inputStream = (InputStream) obj;
                int i = dhxi.a;
                inputStream.getClass();
                return (etqc) evsn.parseFrom(etqc.a, inputStream);
            }
        };
        File fileF = f(dhnvVar);
        fileF.getClass();
        return c(dhnvVar, fdapVar, fileF, fcxyVar);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:31:0x00ab, B:33:0x00bc, B:34:0x00c2, B:36:0x00c8, B:38:0x00d1, B:40:0x00d7, B:41:0x00e9, B:43:0x00f5, B:50:0x0100, B:51:0x0103, B:42:0x00f1, B:48:0x00fe), top: B:82:0x00ab, inners: #5, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dhnv dhnvVar, fdap fdapVar, File file, fcxy fcxyVar) throws Throwable {
        dhxf dhxfVar;
        dhnv dhnvVar2;
        Object obj;
        boolean z;
        feav feavVar;
        feav feavVar2;
        Object obj2;
        fdap fdapVar2;
        dhuh dhuhVarA;
        feav feavVar3;
        feav feavVar4;
        Object obj3;
        File file2;
        File file3;
        if (fcxyVar instanceof dhxf) {
            dhxfVar = (dhxf) fcxyVar;
            int i = dhxfVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxfVar.f = i - Integer.MIN_VALUE;
            } else {
                dhxfVar = new dhxf(this, fcxyVar);
            }
        }
        Object obj4 = dhxfVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dhxfVar.f;
        try {
            if (i2 == 0) {
                fctl.b(obj4);
                try {
                    feavVar = c;
                    dhnvVar2 = dhnvVar;
                } catch (evtj e) {
                    e = e;
                    dhnvVar2 = dhnvVar;
                }
                try {
                    dhxfVar.a = dhnvVar2;
                    dhxfVar.b = fdapVar;
                    obj = file;
                } catch (evtj e2) {
                    e = e2;
                    obj = file;
                    z = true;
                    seq seqVar = (seq) ser.a.createBuilder();
                    seu seuVar = (seu) sev.a.createBuilder();
                    seuVar.copyOnWrite();
                    sev sevVar = (sev) seuVar.instance;
                    sevVar.b |= 1;
                    sevVar.c = z;
                    seqVar.copyOnWrite();
                    ser serVar = (ser) seqVar.instance;
                    sev sevVar2 = (sev) seuVar.build();
                    sevVar2.getClass();
                    serVar.d = sevVar2;
                    serVar.b |= 8;
                    dhuhVarA = this.e.a(dhnvVar2.b);
                    if (dhuhVarA != null) {
                        evqs evqsVar = evqs.b;
                        evqsVar.getClass();
                        evsn evsnVarBuild = seqVar.build();
                        evsnVarBuild.getClass();
                        dhuhVarA.c(dhnvVar2, evqsVar, (ser) evsnVarBuild);
                    }
                    ((ekrd) ((ekrd) b.j()).g(e).h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "readInternal", 168, "ProtectionsPersistence.kt")).q("Corrupted bytes detected. Deleting file to force new download.");
                    feavVar3 = c;
                    dhxfVar.a = obj;
                    dhxfVar.b = feavVar3;
                    dhxfVar.c = null;
                    dhxfVar.g = null;
                    dhxfVar.f = 2;
                    if (feavVar3.b(dhxfVar) != fcylVar) {
                        feavVar4 = feavVar3;
                        obj3 = obj;
                        lby.c((File) obj3, new File(String.valueOf(((File) obj3).getPath()).concat(".new")), new File(String.valueOf(((File) obj3).getPath()).concat(".bak")));
                        return null;
                    }
                    return fcylVar;
                }
                try {
                    dhxfVar.c = obj;
                    dhxfVar.g = (feaz) feavVar;
                    dhxfVar.f = 1;
                    if (feavVar.b(dhxfVar) != fcylVar) {
                        feavVar2 = feavVar;
                        obj2 = obj;
                        fdapVar2 = fdapVar;
                        file2 = new File(String.valueOf(((File) obj2).getPath()).concat(".new"));
                        file3 = new File(String.valueOf(((File) obj2).getPath()).concat(".bak"));
                        if (file3.exists()) {
                        }
                        if (file2.exists()) {
                            file2.toString();
                            Log.e("AtomicFile", "Failed to delete outdated new file ".concat(file2.toString()));
                        }
                        FileInputStream fileInputStream = new FileInputStream((File) obj2);
                        Object objInvoke = fdapVar2.invoke(fileInputStream);
                        fczl.a(fileInputStream, null);
                        return objInvoke;
                    }
                } catch (evtj e3) {
                    e = e3;
                    z = true;
                    seq seqVar2 = (seq) ser.a.createBuilder();
                    seu seuVar2 = (seu) sev.a.createBuilder();
                    seuVar2.copyOnWrite();
                    sev sevVar3 = (sev) seuVar2.instance;
                    sevVar3.b |= 1;
                    sevVar3.c = z;
                    seqVar2.copyOnWrite();
                    ser serVar2 = (ser) seqVar2.instance;
                    sev sevVar22 = (sev) seuVar2.build();
                    sevVar22.getClass();
                    serVar2.d = sevVar22;
                    serVar2.b |= 8;
                    dhuhVarA = this.e.a(dhnvVar2.b);
                    if (dhuhVarA != null) {
                    }
                    ((ekrd) ((ekrd) b.j()).g(e).h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "readInternal", 168, "ProtectionsPersistence.kt")).q("Corrupted bytes detected. Deleting file to force new download.");
                    feavVar3 = c;
                    dhxfVar.a = obj;
                    dhxfVar.b = feavVar3;
                    dhxfVar.c = null;
                    dhxfVar.g = null;
                    dhxfVar.f = 2;
                    if (feavVar3.b(dhxfVar) != fcylVar) {
                    }
                    return fcylVar;
                }
                return fcylVar;
            }
            if (i2 == 1) {
                feaz feazVar = dhxfVar.g;
                Object obj5 = dhxfVar.c;
                fdapVar2 = (fdap) dhxfVar.b;
                dhnv dhnvVar3 = (dhnv) dhxfVar.a;
                try {
                    fctl.b(obj4);
                    feavVar2 = feazVar;
                    obj2 = obj5;
                    dhnvVar2 = dhnvVar3;
                } catch (evtj e4) {
                    e = e4;
                    z = true;
                    obj = obj5;
                    dhnvVar2 = dhnvVar3;
                    seq seqVar22 = (seq) ser.a.createBuilder();
                    seu seuVar22 = (seu) sev.a.createBuilder();
                    seuVar22.copyOnWrite();
                    sev sevVar32 = (sev) seuVar22.instance;
                    sevVar32.b |= 1;
                    sevVar32.c = z;
                    seqVar22.copyOnWrite();
                    ser serVar22 = (ser) seqVar22.instance;
                    sev sevVar222 = (sev) seuVar22.build();
                    sevVar222.getClass();
                    serVar22.d = sevVar222;
                    serVar22.b |= 8;
                    dhuhVarA = this.e.a(dhnvVar2.b);
                    if (dhuhVarA != null) {
                    }
                    ((ekrd) ((ekrd) b.j()).g(e).h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "readInternal", 168, "ProtectionsPersistence.kt")).q("Corrupted bytes detected. Deleting file to force new download.");
                    feavVar3 = c;
                    dhxfVar.a = obj;
                    dhxfVar.b = feavVar3;
                    dhxfVar.c = null;
                    dhxfVar.g = null;
                    dhxfVar.f = 2;
                    if (feavVar3.b(dhxfVar) != fcylVar) {
                    }
                    return fcylVar;
                }
                try {
                    try {
                        file2 = new File(String.valueOf(((File) obj2).getPath()).concat(".new"));
                        try {
                            file3 = new File(String.valueOf(((File) obj2).getPath()).concat(".bak"));
                            if (file3.exists()) {
                                lby.a(file3, (File) obj2);
                            }
                            if (file2.exists() && ((File) obj2).exists() && !file2.delete()) {
                                file2.toString();
                                Log.e("AtomicFile", "Failed to delete outdated new file ".concat(file2.toString()));
                            }
                            FileInputStream fileInputStream2 = new FileInputStream((File) obj2);
                            try {
                                Object objInvoke2 = fdapVar2.invoke(fileInputStream2);
                                fczl.a(fileInputStream2, null);
                                return objInvoke2;
                            } finally {
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (evtj e5) {
                    e = e5;
                    obj = obj2;
                    seq seqVar222 = (seq) ser.a.createBuilder();
                    seu seuVar222 = (seu) sev.a.createBuilder();
                    seuVar222.copyOnWrite();
                    sev sevVar322 = (sev) seuVar222.instance;
                    sevVar322.b |= 1;
                    sevVar322.c = z;
                    seqVar222.copyOnWrite();
                    ser serVar222 = (ser) seqVar222.instance;
                    sev sevVar2222 = (sev) seuVar222.build();
                    sevVar2222.getClass();
                    serVar222.d = sevVar2222;
                    serVar222.b |= 8;
                    dhuhVarA = this.e.a(dhnvVar2.b);
                    if (dhuhVarA != null) {
                    }
                    ((ekrd) ((ekrd) b.j()).g(e).h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "readInternal", 168, "ProtectionsPersistence.kt")).q("Corrupted bytes detected. Deleting file to force new download.");
                    feavVar3 = c;
                    dhxfVar.a = obj;
                    dhxfVar.b = feavVar3;
                    dhxfVar.c = null;
                    dhxfVar.g = null;
                    dhxfVar.f = 2;
                    if (feavVar3.b(dhxfVar) != fcylVar) {
                    }
                    return fcylVar;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar4 = (feav) dhxfVar.b;
                obj3 = (File) dhxfVar.a;
                fctl.b(obj4);
                try {
                    lby.c((File) obj3, new File(String.valueOf(((File) obj3).getPath()).concat(".new")), new File(String.valueOf(((File) obj3).getPath()).concat(".bak")));
                } finally {
                    feavVar4.d();
                }
            }
        } catch (FileNotFoundException unused) {
            ((ekrd) b.h().h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "readInternal", 150, "ProtectionsPersistence.kt")).q("No previous Persephone sync found");
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0222, code lost:
    
        if (e(r2, r1, r4) == r5) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dhnv dhnvVar, etqc etqcVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dhxg dhxgVar;
        Object obj;
        fdat fdatVar2;
        boolean z;
        boolean z2;
        dhnv dhnvVar2;
        etqc etqcVar2;
        boolean z3;
        dhnv dhnvVar3 = dhnvVar;
        etqc etqcVar3 = etqcVar;
        if (fcxyVar instanceof dhxg) {
            dhxgVar = (dhxg) fcxyVar;
            int i = dhxgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxgVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxgVar = new dhxg(this, fcxyVar);
            }
        }
        Object objA = dhxgVar.a;
        Object obj2 = fcyl.a;
        int i2 = dhxgVar.c;
        boolean z4 = false;
        boolean z5 = true;
        if (i2 == 0) {
            fctl.b(objA);
            int iA = etqb.a(etqcVar3.h);
            if (iA == 0) {
                iA = 1;
            }
            int i3 = iA - 2;
            if (i3 == 2) {
                dhxgVar.d = dhnvVar3;
                dhxgVar.e = etqcVar3;
                dhxgVar.f = (dhqk) fdatVar;
                dhxgVar.c = 1;
                Object objB = b(dhnvVar3, dhxgVar);
                if (objB != obj2) {
                    obj = objB;
                    fdatVar2 = fdatVar;
                }
                return obj2;
            }
            if (i3 == 3) {
                return true;
            }
            fdatVar2 = fdatVar;
            z = false;
            z2 = true;
            if (fdatVar2 != null) {
                dhxgVar.d = dhnvVar3;
                dhxgVar.e = etqcVar3;
                dhxgVar.f = null;
                dhxgVar.c = 2;
                objA = fdatVar2.a(etqcVar3, dhxgVar);
                if (objA != obj2) {
                    etqc etqcVar4 = etqcVar3;
                    dhnvVar2 = dhnvVar3;
                    etqcVar2 = etqcVar4;
                    if (((Boolean) objA).booleanValue()) {
                    }
                }
                return obj2;
            }
            z3 = z;
            if (!z3) {
            }
        } else if (i2 == 1) {
            dhqk dhqkVar = dhxgVar.f;
            etqcVar3 = dhxgVar.e;
            dhnv dhnvVar4 = dhxgVar.d;
            fctl.b(objA);
            fdatVar2 = dhqkVar;
            dhnvVar3 = dhnvVar4;
            obj = objA;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                z2 = true;
                return Boolean.valueOf(z2);
            }
            etqcVar2 = dhxgVar.e;
            dhnvVar2 = dhxgVar.d;
            fctl.b(objA);
            z = false;
            z2 = true;
            if (((Boolean) objA).booleanValue()) {
                dhnv dhnvVar5 = dhnvVar2;
                etqcVar3 = etqcVar2;
                dhnvVar3 = dhnvVar5;
                z3 = z2;
                if (!z3) {
                    return Boolean.valueOf(z);
                }
                File fileF = f(dhnvVar3);
                fileF.getClass();
                dhxgVar.d = null;
                dhxgVar.e = null;
                dhxgVar.f = null;
                dhxgVar.c = 3;
            } else {
                dhnv dhnvVar6 = dhnvVar2;
                etqcVar3 = etqcVar2;
                dhnvVar3 = dhnvVar6;
                z3 = z;
                if (!z3) {
                }
            }
        }
        etqc etqcVar5 = (etqc) obj;
        if (etqcVar5 == null) {
            return false;
        }
        evtg evtgVar = etqcVar3.g;
        evtgVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(evtgVar, 10)), 16));
        for (Object obj3 : evtgVar) {
            etqv etqvVar = (etqv) obj3;
            boolean z6 = z4;
            boolean z7 = z5;
            etrb etrbVarB = etrb.b(etqvVar.c);
            if (etrbVarB == null) {
                etrbVarB = etrb.UNRECOGNIZED;
            }
            linkedHashMap.put(new fcti(etrbVarB, new Integer(etqvVar.d)), obj3);
            z4 = z6;
            z5 = z7;
        }
        z = z4;
        z2 = z5;
        evtg<etqv> evtgVar2 = etqcVar5.g;
        evtgVar2.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (etqv etqvVar2 : evtgVar2) {
            etrb etrbVarB2 = etrb.b(etqvVar2.c);
            if (etrbVarB2 == null) {
                etrbVarB2 = etrb.UNRECOGNIZED;
            }
            Integer num = (Integer) linkedHashMap2.get(etrbVarB2);
            int iIntValue = num != null ? num.intValue() : z ? 1 : 0;
            etrb etrbVarB3 = etrb.b(etqvVar2.c);
            if (etrbVarB3 == null) {
                etrbVarB3 = etrb.UNRECOGNIZED;
            }
            etqv etqvVar3 = (etqv) linkedHashMap.get(new fcti(etrbVarB3, new Integer(iIntValue)));
            if (etqvVar3 == null) {
                etqvVar3 = etqvVar2;
            }
            etqvVar3.getClass();
            arrayList.add(etqvVar3);
            etrb etrbVarB4 = etrb.b(etqvVar2.c);
            if (etrbVarB4 == null) {
                etrbVarB4 = etrb.UNRECOGNIZED;
            }
            etrbVarB4.getClass();
            linkedHashMap2.put(etrbVarB4, new Integer(iIntValue + 1));
        }
        etqa etqaVar = (etqa) etqc.a.createBuilder();
        etqaVar.getClass();
        evqs evqsVar = etqcVar5.c;
        evqsVar.getClass();
        etqaVar.copyOnWrite();
        ((etqc) etqaVar.instance).c = evqsVar;
        evqs evqsVar2 = etqcVar5.d;
        evqsVar2.getClass();
        etqaVar.copyOnWrite();
        ((etqc) etqaVar.instance).d = evqsVar2;
        evqs evqsVar3 = etqcVar3.e;
        evqsVar3.getClass();
        etqaVar.copyOnWrite();
        ((etqc) etqaVar.instance).e = evqsVar3;
        etqy etqyVar = etqcVar3.f;
        if (etqyVar == null) {
            etqyVar = etqy.a;
        }
        etqyVar.getClass();
        etqaVar.copyOnWrite();
        etqc etqcVar6 = (etqc) etqaVar.instance;
        etqcVar6.f = etqyVar;
        etqcVar6.b |= 8;
        DesugarCollections.unmodifiableList(etqcVar6.g).getClass();
        etqaVar.copyOnWrite();
        etqc etqcVar7 = (etqc) etqaVar.instance;
        evtg evtgVar3 = etqcVar7.g;
        if (!evtgVar3.c()) {
            etqcVar7.g = evsn.mutableCopy(evtgVar3);
        }
        evpz.addAll(arrayList, etqcVar7.g);
        evsn evsnVarBuild = etqaVar.build();
        evsnVarBuild.getClass();
        etqcVar3 = (etqc) evsnVarBuild;
        if (fdatVar2 != null) {
        }
        z3 = z;
        if (!z3) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(evuh evuhVar, File file, fcxy fcxyVar) throws Throwable {
        dhxh dhxhVar;
        feav feavVar;
        Object obj;
        FileOutputStream fileOutputStream;
        if (fcxyVar instanceof dhxh) {
            dhxhVar = (dhxh) fcxyVar;
            int i = dhxhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxhVar.d = i - Integer.MIN_VALUE;
            } else {
                dhxhVar = new dhxh(this, fcxyVar);
            }
        }
        Object obj2 = dhxhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dhxhVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            feavVar = c;
            dhxhVar.e = (etqc) evuhVar;
            dhxhVar.a = file;
            dhxhVar.f = (feaz) feavVar;
            dhxhVar.d = 1;
            obj = file;
            if (feavVar.b(dhxhVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = dhxhVar.f;
            Object obj3 = dhxhVar.a;
            etqc etqcVar = dhxhVar.e;
            fctl.b(obj2);
            feavVar = feazVar;
            evuhVar = etqcVar;
            obj = obj3;
        }
        try {
            File file2 = new File(String.valueOf(((File) obj).getPath()).concat(".new"));
            File file3 = new File(String.valueOf(((File) obj).getPath()).concat(".bak"));
            if (file3.exists()) {
                lby.a(file3, (File) obj);
            }
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (FileNotFoundException unused) {
                if (!file2.getParentFile().mkdirs()) {
                    file2.toString();
                    throw new IOException("Failed to create directory for ".concat(file2.toString()));
                }
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (FileNotFoundException e) {
                    file2.toString();
                    throw new IOException("Failed to create new file ".concat(file2.toString()), e);
                }
            }
            try {
                evuhVar.writeTo(fileOutputStream);
                if (!lby.b(fileOutputStream)) {
                    Log.e("AtomicFile", "Failed to sync file output stream");
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    Log.e("AtomicFile", "Failed to close file output stream", e2);
                }
                lby.a(file2, (File) obj);
                ((ekrd) b.e().h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "writeInternal", 127, "ProtectionsPersistence.kt")).t("Persephone protections file %s updated.", ((File) obj).getAbsolutePath());
            } catch (IOException e3) {
                ((ekrd) ((ekrd) b.i()).g(e3).h("com/google/android/libraries/abuse/hades/moirai/storage/ProtectionsPersistence", "writeInternal", 132, "ProtectionsPersistence.kt")).t("Error writing persephone sync to file %s", ((File) obj).getAbsolutePath());
                if (!lby.b(fileOutputStream)) {
                    Log.e("AtomicFile", "Failed to sync file output stream");
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    Log.e("AtomicFile", "Failed to close file output stream", e4);
                }
                if (!file2.delete()) {
                    file2.toString();
                    Log.e("AtomicFile", "Failed to delete new file ".concat(file2.toString()));
                }
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }
}
