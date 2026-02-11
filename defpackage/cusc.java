package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cusc {
    public final eg a;
    private final fcsu b;
    private final fcsu c;
    private final ehrb d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cusc(cury curyVar, fcsu fcsuVar, fcsu fcsuVar2, ehrb ehrbVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        ehrbVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = ehrbVar;
        eg egVarG = curyVar.G();
        if (egVarG == null) {
            throw new IllegalStateException("Check failed.");
        }
        this.a = egVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(View view, fcxy fcxyVar) throws Throwable {
        cusa cusaVar;
        Object obj;
        if (fcxyVar instanceof cusa) {
            cusaVar = (cusa) fcxyVar;
            int i = cusaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cusaVar.d = i - Integer.MIN_VALUE;
            } else {
                cusaVar = new cusa(this, fcxyVar);
            }
        }
        Object objC = cusaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cusaVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureC = ((egbf) this.c.b()).c((efwo) this.b.b());
            cusaVar.a = view;
            cusaVar.d = 1;
            objC = fdxs.c(listenableFutureC, cusaVar);
            obj = view;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cusaVar.a;
            fctl.b(objC);
            obj = obj2;
        }
        egbe egbeVar = (egbe) objC;
        View view2 = (View) obj;
        ImageView imageView = (ImageView) view2.findViewById(R.id.hqms_settings_gaia_card_profile_image);
        String str = egbeVar.b().h;
        str.getClass();
        if (true == fdgn.H(str)) {
            str = null;
        }
        if (str != null) {
            this.d.f(str).v(imageView);
        }
        ((TextView) view2.findViewById(R.id.hqms_settings_gaia_card_id)).setText(egbeVar.b().g);
        view2.setOnClickListener(new View.OnClickListener() { // from class: curz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.google.android.apps.photos");
                intent.addCategory("android.intent.category.BROWSABLE");
                intent.setData(Uri.parse("http://photos.google.com/sharing"));
                this.a.a.startActivity(intent);
            }
        });
        return fctx.a;
    }
}
