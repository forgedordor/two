package defpackage;

import android.content.DialogInterface;
import androidx.compose.ui.platform.ComposeView;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dosv extends fcyz implements fdat {
    int a;
    final /* synthetic */ dnuy b;
    final /* synthetic */ dota c;
    final /* synthetic */ List d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dosv(dnuy dnuyVar, dota dotaVar, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnuyVar;
        this.c = dotaVar;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dosv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r6 == r0) goto L28;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            dnuy dnuyVar = this.b;
            this.a = 1;
            obj = dnuyVar.a(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            final dota dotaVar = this.c;
            dpcl dpclVarF = dotaVar.f();
            if (dpclVarF != null) {
                dotc dotcVar = null;
                if (true != this.d.contains(dpxe.i)) {
                    dpclVarF = null;
                }
                if (dpclVarF != null) {
                    dotc dotcVar2 = dotaVar.b;
                    if (dotcVar2 == null) {
                        fdbq.c("views");
                    } else {
                        dotcVar = dotcVar2;
                    }
                    ComposeView composeView = dotcVar.i;
                    if (composeView != null) {
                        composeView.setVisibility(0);
                        dpclVarF.c(new Float(dota.e(dotaVar).j), new fdae() { // from class: doss
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return (dnhl) dotaVar.bG().invoke();
                            }
                        });
                        dpclVarF.c(Boolean.valueOf(dota.e(dotaVar).k), new fdae() { // from class: dost
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return (dnhl) dotaVar.bG().invoke();
                            }
                        });
                        dpclVarF.b(composeView, zBooleanValue, new fdae() { // from class: dosu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                boolean z;
                                dota dotaVar2 = dotaVar;
                                if (((dnhl) dotaVar2.bG().invoke()).b.h()) {
                                    z = false;
                                } else {
                                    eeji eejiVar = new eeji(dotaVar2.A());
                                    eejiVar.l(dotaVar2.A().getString(R.string.attachments_not_supported));
                                    eejiVar.n(dotaVar2.A().getString(R.string.ok_button_text), new DialogInterface.OnClickListener() { // from class: dosl
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i2) {
                                            int i3 = dota.am;
                                            dialogInterface.dismiss();
                                        }
                                    });
                                    eejiVar.a();
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            }
                        });
                    }
                }
            }
        }
        return fctx.a;
        if (((Boolean) obj).booleanValue()) {
            dnuy dnuyVar2 = this.b;
            this.a = 2;
            obj = dnuyVar2.b(this);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dosv(this.b, this.c, this.d, fcxyVar);
    }
}
