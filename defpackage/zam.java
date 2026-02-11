package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zam extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ zan e;
    final /* synthetic */ MessageId f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zam(zan zanVar, MessageId messageId, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = zanVar;
        this.f = messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zam) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b A[Catch: ajlf -> 0x0023, TryCatch #0 {ajlf -> 0x0023, blocks: (B:7:0x0013, B:27:0x0063, B:29:0x007b, B:31:0x0082, B:10:0x001b, B:24:0x004f, B:11:0x001f, B:19:0x0038, B:21:0x003c, B:33:0x00ad, B:16:0x002a), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ajlt ajltVar;
        Object objH;
        Object obj3;
        ajlt ajltVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        try {
        } catch (ajlf e) {
            ekrw ekrwVarJ = zan.a.j();
            ekrwVarJ.X(eksq.a, "BugleDoubleTap");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/doubletap/DoubleTapCallbackUiAdapterImpl$onDoubleTap$1$1", "invokeSuspend", 106, "DoubleTapCallbackUiAdapterImpl.kt")).q("Failed to double tap to react.");
            zan zanVar = this.e;
            cujd cujdVar = (cujd) zanVar.h.b();
            String string = zanVar.b.getString(R.string.double_tap_to_react_failure_toast);
            string.getClass();
            cujdVar.a(string);
        }
        if (i == 0) {
            fctl.b(obj);
            zan zanVar2 = this.e;
            MessageId messageId = this.f;
            this.d = 1;
            obj = zanVar2.e(messageId, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj3 = this.c;
                obj2 = this.b;
                Object obj4 = this.a;
                fctl.b(obj);
                ajltVar2 = obj4;
                ckmc ckmcVar = (ckmc) obj;
                zan zanVar3 = this.e;
                ((zvn) zanVar3.e.b()).a(zanVar3.g(), ajltVar2.b(), (ckmn) obj2, ckmcVar, obj3 == null ? ((anho) obj3).b : null);
                ((zvo) zanVar3.f.b()).d(ckmcVar, (ckmn) obj2, ajltVar2.q());
                zbe zbeVar = (zbe) zanVar3.g.b();
                auvw.k(zbeVar.a, null, null, new zbd(zbeVar, null), 3);
                return fctx.a;
            }
            obj2 = this.b;
            Object obj5 = this.a;
            fctl.b(obj);
            ajltVar = obj5;
            anho anhoVar = (anho) obj;
            zan zanVar4 = this.e;
            this.a = ajltVar;
            this.b = obj2;
            this.c = anhoVar;
            this.d = 3;
            objH = zanVar4.h(anhoVar);
            if (objH != fcylVar) {
                obj3 = anhoVar;
                obj = objH;
                ajltVar2 = ajltVar;
                ckmc ckmcVar2 = (ckmc) obj;
                zan zanVar32 = this.e;
                ((zvn) zanVar32.e.b()).a(zanVar32.g(), ajltVar2.b(), (ckmn) obj2, ckmcVar2, obj3 == null ? ((anho) obj3).b : null);
                ((zvo) zanVar32.f.b()).d(ckmcVar2, (ckmn) obj2, ajltVar2.q());
                zbe zbeVar2 = (zbe) zanVar32.g.b();
                auvw.k(zbeVar2.a, null, null, new zbd(zbeVar2, null), 3);
                return fctx.a;
            }
            return fcylVar;
        }
        fctl.b(obj);
        ajlt ajltVar3 = (ajlt) obj;
        if (ajltVar3 == null) {
            return fctx.a;
        }
        obj2 = ckmn.DOUBLE_TAP_TO_REACT;
        zan zanVar5 = this.e;
        this.a = ajltVar3;
        this.b = obj2;
        this.d = 2;
        Object objD = zanVar5.d(ajltVar3, this);
        if (objD != fcylVar) {
            ajltVar = ajltVar3;
            obj = objD;
            anho anhoVar2 = (anho) obj;
            zan zanVar42 = this.e;
            this.a = ajltVar;
            this.b = obj2;
            this.c = anhoVar2;
            this.d = 3;
            objH = zanVar42.h(anhoVar2);
            if (objH != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zam(this.e, this.f, fcxyVar);
    }
}
