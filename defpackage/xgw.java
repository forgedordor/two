package defpackage;

import android.view.View;
import j$.time.Instant;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xgw implements xhr {
    private final vuq b;
    private final xhr c;
    private final xhh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xgw(vuq vuqVar, xhr xhrVar, xhh xhhVar) {
        xhhVar.getClass();
        this.b = vuqVar;
        this.c = xhrVar;
        this.d = xhhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final int a() {
        return this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final dowz b() {
        return this.c.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final Object c(View view, fcxy fcxyVar) {
        return this.c.c(view, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(View view, Instant instant, fcxy fcxyVar) throws Throwable {
        xgv xgvVar;
        Object vuuVar;
        if (fcxyVar instanceof xgv) {
            xgvVar = (xgv) fcxyVar;
            int i = xgvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xgvVar.c = i - Integer.MIN_VALUE;
            } else {
                xgvVar = new xgv(this, fcxyVar);
            }
        }
        Object objC = xgvVar.a;
        Object obj = fcyl.a;
        int i2 = xgvVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            xgvVar.d = instant;
            xgvVar.c = 1;
            objC = c(view, xgvVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            instant = xgvVar.d;
            fctl.b(objC);
        }
        xhq xhqVar = (xhq) objC;
        emsp emspVar = null;
        if ((xhqVar instanceof xhn) || (xhqVar instanceof xho)) {
            vuuVar = new vuu(this.d);
        } else {
            if (!(xhqVar instanceof xhp)) {
                throw new fctg();
            }
            xhh xhhVar = this.d;
            Instant instant2 = ((xhp) xhqVar).a;
            vuuVar = new vuv(xhhVar, instant2 != null ? eooc.a(instant2, instant) : null);
        }
        vuq vuqVar = this.b;
        ekrw ekrwVarG = vuw.a.g();
        ekrwVarG.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/analytics/cuj/interactions/ShortcutClickLogger", "logInteractionEnd", 32, "ShortcutClickLogger.kt")).t("ShortcutClickLogger.logInteractionEnd %s", vuuVar);
        if (!(vuuVar instanceof vuu)) {
            if (!(vuuVar instanceof vuv)) {
                vuuVar.toString();
                throw new UnsupportedOperationException("Unexpected InteractionMetadata.End<ShortcutClick>: ".concat(vuuVar.toString()));
            }
            vuv vuvVar = (vuv) vuuVar;
            xhh xhhVar2 = vuvVar.a;
            if (fdbq.f(xhhVar2, xgx.a)) {
                emspVar = emsp.CONTACT;
            } else if (fdbq.f(xhhVar2, xgy.a)) {
                emspVar = emsp.FILE;
            } else if (fdbq.f(xhhVar2, xgz.a)) {
                emspVar = emsp.CAMERA_GALLERY;
            } else if (fdbq.f(xhhVar2, xha.a)) {
                emspVar = emsp.EMOTIVE;
            } else if (fdbq.f(xhhVar2, xhc.a)) {
                emspVar = emsp.LOCATION;
            } else if (fdbq.f(xhhVar2, xhg.a)) {
                emspVar = emsp.EMOTIVE;
            } else if (fdbq.f(xhhVar2, xhf.a)) {
                emspVar = emsp.SELFIE_GIF;
            } else if (fdbq.f(xhhVar2, xhd.a)) {
                emspVar = emsp.UNKNOWN_COMPOSE_SCREEN_CATEGORY;
            } else if (!fdbq.f(xhhVar2, xhe.a) && !fdbq.f(xhhVar2, xhb.a)) {
                throw new fctg();
            }
            emsp emspVar2 = emspVar;
            if (emspVar2 != null) {
                ((vuw) vuqVar).b.d(emspVar2, emsr.EXPANDED, emsj.UNKNOWN_OPENING_SOURCE, emsl.UNKNOWN_OPENING_STATE, null, vuvVar.b);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final List e() {
        return this.c.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.xhr
    public final boolean f() {
        return this.c.f();
    }
}
