package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abno {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/dittosatellite/intent/DraftMessageJsBridgeRequestSender");
    public static final cqce b = cqce.g("Bugle", "DraftMessageJsBridgeRequestSender");
    public final Context c;
    public final fcyh d;
    public final fdjx e;
    private final fcyh f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abno(Context context, fcyh fcyhVar, fcyh fcyhVar2, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2) {
        context.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.c = context;
        this.d = fcyhVar;
        this.f = fcyhVar2;
        this.e = fdjxVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(Intent intent) {
        return intent != null && fdbq.f("ForwardDraftIntentToDittoAction", intent.getAction());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Intent intent, fcxy fcxyVar) throws Throwable {
        abnl abnlVar;
        epnx epnxVar;
        ArrayList parcelableArrayListExtra;
        epnx epnxVar2;
        String[] stringArrayExtra;
        String stringExtra;
        if (fcxyVar instanceof abnl) {
            abnlVar = (abnl) fcxyVar;
            int i = abnlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                abnlVar.c = i - Integer.MIN_VALUE;
            } else {
                abnlVar = new abnl(this, fcxyVar);
            }
        }
        Object obj = abnlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = abnlVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!c(intent)) {
                return null;
            }
            epnxVar = (epnx) epnz.a.createBuilder();
            epnxVar.getClass();
            if (intent != null && (stringExtra = intent.getStringExtra("DittoDraftIntentBody")) != null) {
                epnxVar.copyOnWrite();
                ((epnz) epnxVar.instance).c = stringExtra;
            }
            if (intent != null && (stringArrayExtra = intent.getStringArrayExtra("DittoDraftIntentRecipients")) != null) {
                List listN = fcur.N(stringArrayExtra);
                epnxVar.copyOnWrite();
                epnz epnzVar = (epnz) epnxVar.instance;
                evtg evtgVar = epnzVar.b;
                if (!evtgVar.c()) {
                    epnzVar.b = evsn.mutableCopy(evtgVar);
                }
                evpz.addAll(listN, epnzVar.b);
            }
            epnxVar.copyOnWrite();
            ((epnz) epnxVar.instance).d = epny.a(4);
            if (intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("DittoDraftIntentAttachments")) != null) {
                abnlVar.d = epnxVar;
                abnlVar.c = 1;
                Object objA = fdin.a(eicg.a(this.f), new abnj(null, parcelableArrayListExtra, this), abnlVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                epnxVar2 = epnxVar;
            }
            return epnxVar.build();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        epnxVar2 = abnlVar.d;
        fctl.b(obj);
        List list = (List) obj;
        Iterator it = list.iterator();
        int iD = 0;
        while (it.hasNext()) {
            iD += ((epns) it.next()).c.d();
        }
        long j = iD;
        long size = list.size();
        fcsu fcsuVar = this.g;
        ((ains) fcsuVar.b()).g("Bugle.Satellite.Jsbridge.Attachment.Bytes", j);
        ((ains) fcsuVar.b()).g("Bugle.Satellite.Jsbridge.Attachment.Count", size);
        if (j > ((Number) abmt.k.e()).longValue()) {
            cqbd cqbdVarC = b.c();
            cqbdVarC.I("Total size of attachments has been exceeded.");
            cqbdVarC.y("Total size in bytes", iD);
            cqbdVarC.r();
            throw new abmv();
        }
        epnxVar2.copyOnWrite();
        epnz epnzVar2 = (epnz) epnxVar2.instance;
        epnz epnzVar3 = epnz.a;
        evtg evtgVar2 = epnzVar2.e;
        if (!evtgVar2.c()) {
            epnzVar2.e = evsn.mutableCopy(evtgVar2);
        }
        evpz.addAll(list, epnzVar2.e);
        epnxVar = epnxVar2;
        return epnxVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(eppi eppiVar) {
        abod abodVarA = ((aboe) this.h.b()).a();
        abodVarA.d = true;
        abodVarA.d(abou.FOREGROUND, eppiVar);
    }
}
