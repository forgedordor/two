package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csbe implements csbb {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/automationdetection/DroidguardAutomationDetectorImpl");
    private static final Set c = new LinkedHashSet();
    private static final Set d = new LinkedHashSet();
    public final Context b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csbe(Context context) {
        context.getClass();
        this.b = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.csbb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(basd basdVar, Map map, fcxy fcxyVar) throws Throwable {
        csbc csbcVar;
        eieu eieuVar;
        fdci fdciVar;
        Exception e;
        if (fcxyVar instanceof csbc) {
            csbcVar = (csbc) fcxyVar;
            int i = csbcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csbcVar.c = i - Integer.MIN_VALUE;
            } else {
                csbcVar = new csbc(this, fcxyVar);
            }
        }
        Object obj = csbcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csbcVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(csbcVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("DroidguardAutomationDetectorImpl#getDroidguardBlob");
            try {
                if (!h(basdVar)) {
                    fczl.a(eieuVarH, null);
                    return null;
                }
                fdciVar = new fdci();
                try {
                    long j = fdhi.a;
                    Object objE = crtr.G.e();
                    objE.getClass();
                    long jG = fdhk.g(((Number) objE).longValue(), fdhl.c);
                    csbd csbdVar = new csbd(fdciVar, this, map, null);
                    csbcVar.e = eieuVarH;
                    csbcVar.d = fdciVar;
                    csbcVar.c = 1;
                    if (fdna.b(jG, csbdVar, csbcVar) == fcylVar) {
                        return fcylVar;
                    }
                    eieuVar = eieuVarH;
                } catch (Exception e2) {
                    e = e2;
                    eieuVar = eieuVarH;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
                    ekrdVar.Z(eksk.FULL);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/automationdetection/DroidguardAutomationDetectorImpl", "getDroidguardBlob", 98, "DroidguardAutomationDetectorImpl.kt")).q("Automation Detection: getDroidguardBlob failed");
                    Object obj2 = fdciVar.a;
                    fczl.a(eieuVar, null);
                    return obj2;
                }
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = csbcVar.d;
            eieuVar = csbcVar.e;
            try {
                try {
                    fctl.b(obj);
                } catch (Exception e3) {
                    e = e3;
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleSpam");
                    ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                    ekrdVar2.Z(eksk.FULL);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/spam/automationdetection/DroidguardAutomationDetectorImpl", "getDroidguardBlob", 98, "DroidguardAutomationDetectorImpl.kt")).q("Automation Detection: getDroidguardBlob failed");
                    Object obj22 = fdciVar.a;
                    fczl.a(eieuVar, null);
                    return obj22;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        Object obj222 = fdciVar.a;
        fczl.a(eieuVar, null);
        return obj222;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csbb
    public final Object b(fcxy fcxyVar) throws Throwable {
        Object objB = cezm.a.a(this.b).b(fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csbb
    public final synchronized void c(ConversationIdType conversationIdType) {
        c.add(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csbb
    public final synchronized void d(basd basdVar, ConversationIdType conversationIdType) {
        basdVar.getClass();
        conversationIdType.getClass();
        if (g(conversationIdType)) {
            d.add(basdVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csbb
    public final synchronized void e(ConversationIdType conversationIdType) {
        Set set = c;
        if (set.contains(conversationIdType)) {
            set.remove(conversationIdType);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csbb
    public final synchronized void f(basd basdVar) {
        Set set = d;
        if (set.contains(basdVar)) {
            set.remove(basdVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean g(ConversationIdType conversationIdType) {
        return c.contains(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean h(basd basdVar) {
        basdVar.getClass();
        return d.contains(basdVar);
    }
}
