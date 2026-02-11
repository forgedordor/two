package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edso extends edsj {
    public lxo ah;
    public dtau ai;
    public eddy aj;
    public eduu ak;
    public dtar al;
    public edtf am;
    private iv an;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = LayoutInflater.from(z()).inflate(R.layout.profile_picture_remove_dialog, viewGroup);
        this.an.a.b(viewInflate);
        this.an.setTitle(R.string.op3_remove_dialog_title);
        return viewInflate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void ae(Bundle bundle) {
        super.ae(bundle);
        this.am.a().f(Q(), new lvz() { // from class: edsk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lvz
            public final void a(Object obj) {
                edhm edhmVar = (edhm) obj;
                if (edhmVar.d() == 4) {
                    edso edsoVar = this.a;
                    String strB = ((edml) edhmVar.b().c()).b();
                    ImageView imageView = (ImageView) edsoVar.Q.findViewById(R.id.photo_picker_remove_monogram);
                    eddy eddyVar = edsoVar.aj;
                    Uri uri = Uri.parse(strB);
                    edea edeaVar = new edea();
                    edeaVar.a.add(eddz.FORCE_MONOGRAM);
                    edeaVar.c();
                    edeaVar.a();
                    eddyVar.f(uri, edeaVar, imageView);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edsj, defpackage.dn, defpackage.ea
    public final void g(Context context) {
        super.g(context);
        if (((edsj) this).ag) {
            return;
        }
        eygl.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dn
    public final Dialog gK(Bundle bundle) {
        eeji eejiVar = new eeji(z(), R.style.ThemeOverlay_PhotoPicker_MaterialAlertDialog);
        eejiVar.r(R.string.op3_preview_remove, new DialogInterface.OnClickListener() { // from class: edsl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
            @Override // android.content.DialogInterface.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(DialogInterface dialogInterface, int i) {
                edso edsoVar = this.a;
                edsoVar.al.c(i);
                edmj edmjVar = edsoVar.am.b;
                if (edmjVar.g.compareAndSet(false, true)) {
                    edhd edhdVar = (edhd) edmjVar.j;
                    if (edhdVar.b == 4) {
                        ejwi ejwiVar = edhdVar.a;
                        if (ejwiVar.g()) {
                            edmjVar.c(edhm.e((edml) ejwiVar.c()));
                        } else {
                            edmjVar.c(edhm.h());
                        }
                        edmjVar.e(exwf.OBAKE_MDI_REMOVE_PHOTO);
                        edmjVar.i.c(exwf.OBAKE_MDI_DELETE_PERSON_PHOTO_ME);
                        eork.r(edmjVar.d.a(), new edmh(edmjVar), edmjVar.c);
                    }
                }
                edsoVar.ak.o();
            }
        });
        eejiVar.m(R.string.op3_remove_dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: edsm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                edso edsoVar = this.a;
                edsoVar.al.c(i);
                edsoVar.hh();
            }
        });
        iv ivVarCreate = eejiVar.create();
        this.an = ivVarCreate;
        ivVarCreate.setOnShowListener(new dtas(this, new DialogInterface.OnShowListener() { // from class: edsn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                edso edsoVar = this.a;
                edsoVar.al.b(89760).a();
                edsoVar.al.a(-1, 89761).a();
                edsoVar.al.a(-2, 89762).a();
                dtat.c(edsoVar);
            }
        }));
        return this.an;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dn, defpackage.ea
    public final void h(Bundle bundle) {
        super.h(bundle);
        this.al = this.ai.a(this);
        this.am = (edtf) this.ah.a(edtf.class);
    }
}
