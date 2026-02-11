package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Duration;
import j$.time.Instant;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckdh implements bayb {
    public final fcsu a;
    public Instant b;
    private final fdjx c;
    private final fcyh d;
    private final arvu e;
    private final fcsu f;
    private basd g;
    private MessageIdType h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckdh(fdjx fdjxVar, fcyh fcyhVar, arvu arvuVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        arvuVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.c = fdjxVar;
        this.d = fcyhVar;
        this.e = arvuVar;
        this.a = fcsuVar;
        this.f = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x005d */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        ckdg ckdgVar;
        String strAB;
        if (fcxyVar instanceof ckdg) {
            ckdgVar = (ckdg) fcxyVar;
            int i = ckdgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckdgVar.d = i - Integer.MIN_VALUE;
            } else {
                ckdgVar = new ckdg(this, fcxyVar);
            }
        }
        Object objA = ckdgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ckdgVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            ckdgVar.a = messageCoreData;
            ckdgVar.d = 1;
            basd basdVar = this.g;
            objA = (basdVar == null || (strAB = messageCoreData.aB()) == null) ? null : fdin.a(eicg.a(this.d), new ckdf(null, this, basdVar, strAB), ckdgVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        messageCoreData = ckdgVar.a;
        fctl.b(objA);
        Duration duration = (Duration) objA;
        ckcp ckcpVar = (ckcp) this.f.b();
        long jT = messageCoreData.t();
        MessageIdType messageIdType = this.h;
        if (duration == null) {
            duration = Duration.ZERO;
        }
        Duration duration2 = duration;
        duration2.getClass();
        ckcw ckcwVar = new ckcw(jT, messageIdType, duration2, ckdi.a(messageCoreData));
        ckdgVar.a = null;
        ckdgVar.d = 2;
        Object objA2 = fdin.a(eicg.a(ckcpVar.a), new ckco(null, ckcpVar, ckcwVar), ckdgVar);
        if (objA2 != fcylVar) {
            objA2 = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final void d(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        if (this.e.a()) {
            if (this.g == null && this.b == null) {
                return;
            }
            auvw.k(this.c, null, null, new ckde(this, messageCoreData, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.bayb
    public final void e(MessageCoreData messageCoreData) throws IOException {
        messageCoreData.getClass();
        if (!this.e.a()) {
            return;
        }
        eieu eieuVarH = eiiy.h("DeleteOnRcsMessageReceivedListener#beforeMessageInserted");
        try {
            basd basdVarA = ckdi.a(messageCoreData);
            this.g = basdVarA;
            if (basdVarA == null) {
                fczl.a(eieuVarH, null);
                return;
            }
            messageCoreData.bx(true);
            this.b = Instant.ofEpochMilli(messageCoreData.o());
            messageCoreData.bz(true);
            fczl.a(eieuVarH, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.bayb
    public final void k(MessageCoreData messageCoreData) throws IOException {
        messageCoreData.getClass();
        eieu eieuVarH = eiiy.h("DeleteOnRcsMessageReceivedListener#onInsertedInTransaction");
        try {
            ckdc ckdcVar = (ckdc) this.a.b();
            basd basdVar = this.g;
            if (basdVar == null) {
                fczl.a(eieuVarH, null);
                return;
            }
            String strAB = messageCoreData.aB();
            if (strAB == null) {
                fczl.a(eieuVarH, null);
            } else {
                this.h = ckdcVar.a(basdVar, strAB);
                fczl.a(eieuVarH, null);
            }
        } finally {
        }
    }

    @Override // defpackage.bayb
    public final /* synthetic */ void g(MessageCoreData messageCoreData) {
    }
}
