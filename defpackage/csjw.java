package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.chat.smartmessaging.smartreply.android.models.mediapipe.TextClassifier;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csjw implements cscu, cqci {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection");
    private final Context b;
    private final fcsu c;
    private final AtomicReference d;
    private final AtomicReference e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csjw(Context context, fcsu fcsuVar) {
        context.getClass();
        fcsuVar.getClass();
        this.b = context;
        this.c = fcsuVar;
        this.d = new AtomicReference(null);
        this.e = new AtomicReference(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final csdl a() {
        return csdl.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu b() {
        return eiiy.a("MessageScamGuardSpamProtection.classify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ eieu c() {
        return csct.a();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f0, code lost:
    
        if (r0 != r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cscu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(csch cschVar, fcxy fcxyVar) throws Throwable {
        csjt csjtVar;
        String str;
        csjr csjrVar;
        eoff eoffVar;
        if (fcxyVar instanceof csjt) {
            csjtVar = (csjt) fcxyVar;
            int i = csjtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csjtVar.c = i - Integer.MIN_VALUE;
            } else {
                csjtVar = new csjt(this, fcxyVar);
            }
        }
        csjt csjtVar2 = csjtVar;
        Object objH = csjtVar2.a;
        Object obj = fcyl.a;
        int i2 = csjtVar2.c;
        if (i2 == 0) {
            fctl.b(objH);
            if (!((Boolean) csjs.a.e()).booleanValue()) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "classify", 67, "MessageScamGuardSpamProtection.kt")).q("feature flag disabled. skipping msg");
                return csdc.a();
            }
            if (!((Boolean) this.e.getAndSet(true)).booleanValue()) {
                try {
                    cqdk.b("mediapipe_tasks_vision_jni");
                } catch (Throwable th) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSpam");
                    ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "initJniOnce", 114, "MessageScamGuardSpamProtection.kt")).q("couldn't load jni lib");
                }
            }
            if (cschVar.m != 3) {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "classify", 72, "MessageScamGuardSpamProtection.kt")).q("ineligible message, skipping msg");
                return csdc.a();
            }
            String str2 = cschVar.l;
            if (str2 == null || fdgn.H(str2)) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "classify", 77, "MessageScamGuardSpamProtection.kt")).q("empty text message, skipping msg");
                return csdc.a();
            }
            if (((Boolean) csjs.d.e()).booleanValue()) {
                fdkf fdkfVar = cschVar.b;
                csjtVar2.d = str2;
                csjtVar2.c = 1;
                Object objC = fdkfVar.c(csjtVar2);
                if (objC != obj) {
                    objH = objC;
                    str = str2;
                }
                return obj;
            }
            str = str2;
            csjtVar2.d = str;
            csjtVar2.c = 2;
            objH = h(csjtVar2);
        } else if (i2 == 1) {
            str = csjtVar2.d;
            fctl.b(objH);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = csjtVar2.d;
            fctl.b(objH);
            TextClassifier textClassifier = (TextClassifier) objH;
            if (textClassifier == null) {
                ekrw ekrwVarE4 = a.e();
                ekrwVarE4.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "classify", 92, "MessageScamGuardSpamProtection.kt")).q("no available model, skipping msg");
                return csdc.a();
            }
            eieu eieuVarH = eiiy.h("MessageScamGuardSpamProtection#classify");
            try {
                ejne ejneVarB = textClassifier.b(str);
                ejneVarB.getClass();
                if (((euyf) ejneVarB.b()).a.isEmpty()) {
                    csjrVar = null;
                } else {
                    Iterator it = ((euyf) ejneVarB.b()).a.iterator();
                    csjrVar = null;
                    while (it.hasNext()) {
                        for (euyh euyhVar : ((euyj) it.next()).c()) {
                            if (csjrVar == null || euyhVar.a() > csjrVar.b) {
                                csjrVar = new csjr(euyhVar.c(), euyhVar.a());
                            }
                        }
                    }
                }
                if (csjrVar == null) {
                    csdd csddVarA = csdc.a();
                    fczl.a(eieuVarH, null);
                    return csddVarA;
                }
                fczl.a(eieuVarH, null);
                String str3 = csjrVar.a;
                if (fdbq.f("Scam", str3)) {
                    eoffVar = ((double) csjrVar.b) > ((Number) csjs.c.e()).doubleValue() ? eoff.SPAM : eoff.NO_VERDICT;
                }
                return new csdd(eoffVar, new csdo(fdbq.f("Scam", str3) ? csjrVar.b : 0.0d), null, null, null, 28);
            } finally {
            }
        }
        csef csefVar = (csef) objH;
        if (csefVar != null && (csefVar.h > 1 || csefVar.g > 0)) {
            ekrw ekrwVarE5 = a.e();
            ekrwVarE5.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarE5.h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "classify", 86, "MessageScamGuardSpamProtection.kt")).q("skipping msg, running is conservative mode");
            return csdc.a();
        }
        csjtVar2.d = str;
        csjtVar2.c = 2;
        objH = h(csjtVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ Object e(csch cschVar, int i, fcxy fcxyVar) {
        return csct.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ boolean f() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        csju csjuVar;
        ejha ejhaVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof csju) {
            csjuVar = (csju) fcxyVar;
            int i = csjuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csjuVar.c = i - Integer.MIN_VALUE;
            } else {
                csjuVar = new csju(this, fcxyVar);
            }
        }
        Object objC = csjuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csjuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Object objE = csjs.b.e();
            objE.getClass();
            List listR = fdgn.R((CharSequence) objE, new char[]{':'});
            if (listR.size() == 2) {
                ejgz ejgzVar = (ejgz) ejha.a.createBuilder();
                ejhb ejhbVar = (ejhb) ejhc.a.createBuilder();
                String str = (String) listR.get(0);
                ejhbVar.copyOnWrite();
                ejhc ejhcVar = (ejhc) ejhbVar.instance;
                str.getClass();
                ejhcVar.b = 2 | ejhcVar.b;
                ejhcVar.d = str;
                String str2 = (String) listR.get(1);
                ejhbVar.copyOnWrite();
                ejhc ejhcVar2 = (ejhc) ejhbVar.instance;
                str2.getClass();
                ejhcVar2.b |= 1;
                ejhcVar2.c = str2;
                ejgzVar.copyOnWrite();
                ejha ejhaVar2 = (ejha) ejgzVar.instance;
                ejhc ejhcVar3 = (ejhc) ejhbVar.build();
                ejhcVar3.getClass();
                ejhaVar2.c = ejhcVar3;
                ejhaVar2.b |= 1;
                ejhaVar = (ejha) ejgzVar.build();
            } else {
                ejhaVar = null;
            }
            if (ejhaVar == null) {
                return null;
            }
            ejly ejlyVar = (ejly) this.c.b();
            if (!eicg.b(csjuVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("MessageScamGuardSpamProtection#getDownloadedUriAsync");
            try {
                ListenableFuture listenableFutureD = ejlyVar.d(ejhaVar);
                listenableFutureD.getClass();
                csjuVar.d = eieuVarH;
                csjuVar.c = 1;
                objC = fdxs.c(listenableFutureD, csjuVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csjuVar.d;
            try {
                fctl.b(objC);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        Optional optional = (Optional) objC;
        fczl.a(eieuVar, null);
        if (optional.isPresent()) {
            List<String> pathSegments = Uri.parse((String) optional.get()).getPathSegments();
            Context context = this.b;
            String absolutePath = context.getFilesDir().getAbsolutePath();
            absolutePath.getClass();
            String str3 = pathSegments.get(0);
            str3.getClass();
            if (fdgn.n(absolutePath, str3)) {
                File filesDir = context.getFilesDir();
                List<String> listSubList = pathSegments.subList(1, pathSegments.size());
                String str4 = File.separator;
                str4.getClass();
                return new File(filesDir, fcva.aF(listSubList, str4, null, null, null, 62));
            }
        }
        return null;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1 A[Catch: all -> 0x00af, TryCatch #3 {all -> 0x00af, blocks: (B:36:0x0098, B:37:0x009a, B:42:0x00a7, B:40:0x00a1, B:35:0x0073), top: B:58:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        csjv csjvVar;
        eieu eieuVar;
        Throwable th;
        TextClassifier textClassifierA;
        AtomicReference atomicReference;
        if (fcxyVar instanceof csjv) {
            csjvVar = (csjv) fcxyVar;
            int i = csjvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csjvVar.c = i - Integer.MIN_VALUE;
            } else {
                csjvVar = new csjv(this, fcxyVar);
            }
        }
        Object obj = csjvVar.a;
        Object obj2 = fcyl.a;
        int i2 = csjvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            TextClassifier textClassifier = (TextClassifier) this.d.get();
            if (textClassifier != null) {
                return textClassifier;
            }
            if (!eicg.b(csjvVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("MessageScamGuardSpamProtection#loadClassifier");
            try {
                csjvVar.d = eieuVarH;
                csjvVar.c = 1;
                Object objG = g(csjvVar);
                if (objG == obj2) {
                    return obj2;
                }
                eieuVar = eieuVarH;
                obj = objG;
            } catch (Throwable th2) {
                eieuVar = eieuVarH;
                th = th2;
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "loadClassifier", 169, "MessageScamGuardSpamProtection.kt")).q("unable to create the msg model from path");
                atomicReference = this.d;
                while (!atomicReference.compareAndSet(null, textClassifierA)) {
                }
                Object obj3 = atomicReference.get();
                fczl.a(eieuVar, null);
                return obj3;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csjvVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSpam");
                    ((ekrd) ((ekrd) ekrwVarJ2).g(th).h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "loadClassifier", 169, "MessageScamGuardSpamProtection.kt")).q("unable to create the msg model from path");
                    atomicReference = this.d;
                    while (!atomicReference.compareAndSet(null, textClassifierA)) {
                    }
                    Object obj32 = atomicReference.get();
                    fczl.a(eieuVar, null);
                    return obj32;
                } finally {
                }
            }
        }
        File file = (File) obj;
        textClassifierA = file != null ? TextClassifier.a(this.b, file) : null;
        atomicReference = this.d;
        while (!atomicReference.compareAndSet(null, textClassifierA) && atomicReference.get() == null) {
        }
        Object obj322 = atomicReference.get();
        fczl.a(eieuVar, null);
        return obj322;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqci
    public final void i(int i) {
        TextClassifier textClassifier;
        if (i < 40 || (textClassifier = (TextClassifier) this.d.getAndSet(null)) == null) {
            return;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/messagescamguard/MessageScamGuardSpamProtection", "reclaimMemory", 194, "MessageScamGuardSpamProtection.kt")).q("trimming memory: closing msg model.");
        textClassifier.close();
    }
}
