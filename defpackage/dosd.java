package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dosd extends dora {
    public dorh ag;
    public fdap ah;
    public dose aj;
    public String ak;
    public String al;
    public boolean am;
    public addy ao;
    public adgp ap;
    public fdae ai = new fdae() { // from class: dori
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return fctx.a;
        }
    };
    public dorb an = dorb.MEDIA_TYPE_UNKNOWN;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dosh aW() {
        return aZ().c().isChecked() ? dosh.a : dosh.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final CharSequence bd(fdap fdapVar) {
        dosi dosiVar = new dosi();
        fdapVar.invoke(dosiVar);
        CharSequence[] charSequenceArr = new CharSequence[2];
        String strValueOf = String.valueOf(dosiVar.a);
        eg egVarFg = fg();
        SpannableString spannableStringA = dosf.a(strValueOf.concat("\n"));
        spannableStringA.setSpan(new TextAppearanceSpan(egVarFg, R.style.TextAppearance_GoogleMaterial_Subhead1), 0, spannableStringA.length(), 33);
        charSequenceArr[0] = spannableStringA;
        CharSequence charSequence = dosiVar.b;
        charSequenceArr[1] = charSequence != null ? dosf.a(charSequence) : null;
        CharSequence charSequenceConcat = TextUtils.concat(charSequenceArr);
        charSequenceConcat.getClass();
        return charSequenceConcat;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdv, defpackage.ea
    public View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        super.M(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.gallery_google_photos_send_type_select_tray, viewGroup, false);
        viewInflate.getClass();
        return viewInflate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dorh aZ() {
        dorh dorhVar = this.ag;
        if (dorhVar != null) {
            return dorhVar;
        }
        fdbq.c("binding");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdv, defpackage.ea
    public void ap(View view, Bundle bundle) throws Resources.NotFoundException {
        int i;
        int i2;
        view.getClass();
        super.ap(view, bundle);
        this.ak = B().getString(R.string.gallery_google_photos_option_tray_type_photos_link_learn_more_link);
        this.ag = new dorh(view);
        RadioButton radioButtonC = aZ().c();
        radioButtonC.setChecked(true);
        radioButtonC.setLinksClickable(true);
        radioButtonC.setMovementMethod(LinkMovementMethod.getInstance());
        final String string = radioButtonC.getResources().getString(R.string.gallery_google_photos_option_tray_type_photos_link_title);
        string.getClass();
        final String string2 = radioButtonC.getResources().getString(R.string.gallery_google_photos_option_tray_type_photos_link_body);
        string2.getClass();
        final String string3 = radioButtonC.getResources().getString(R.string.gallery_google_photos_option_tray_type_photos_link_learn_more);
        string3.getClass();
        radioButtonC.setText(bd(new fdap() { // from class: dorm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dosi dosiVar = (dosi) obj;
                dosiVar.getClass();
                dosiVar.a = string;
                CharSequence charSequenceB = dosf.b(string2, " ");
                charSequenceB.getClass();
                String str = this.ak;
                if (str == null) {
                    fdbq.c("learnMoreUrl");
                    str = null;
                }
                String str2 = string3;
                str.getClass();
                SpannableString spannableStringA = dosf.a(str2);
                spannableStringA.setSpan(new URLSpan(str), 0, spannableStringA.length(), 33);
                dosiVar.b = dosf.b(charSequenceB, spannableStringA);
                return fctx.a;
            }
        }));
        RadioButton radioButton = (RadioButton) aZ().b.a();
        Resources resources = radioButton.getResources();
        int iOrdinal = this.an.ordinal();
        if (iOrdinal == 0) {
            i = R.string.gallery_google_photos_option_tray_type_attachment_title_unknown;
        } else if (iOrdinal == 1) {
            i = R.string.gallery_google_photos_option_tray_type_attachment_title_video;
        } else {
            if (iOrdinal != 2) {
                throw new fctg();
            }
            i = R.string.gallery_google_photos_option_tray_type_attachment_title_image;
        }
        final String string4 = resources.getString(i);
        string4.getClass();
        Resources resources2 = radioButton.getResources();
        int iOrdinal2 = this.an.ordinal();
        if (iOrdinal2 == 0) {
            i2 = R.string.gallery_google_photos_option_tray_type_attachment_body_unknown;
        } else if (iOrdinal2 == 1) {
            i2 = R.string.gallery_google_photos_option_tray_type_attachment_body_video;
        } else {
            if (iOrdinal2 != 2) {
                throw new fctg();
            }
            i2 = R.string.gallery_google_photos_option_tray_type_attachment_body_image;
        }
        final String string5 = resources2.getString(i2);
        string5.getClass();
        radioButton.setText(bd(new fdap() { // from class: dorq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dosi dosiVar = (dosi) obj;
                dosiVar.getClass();
                dosiVar.a = string4;
                dosiVar.b = string5;
                return fctx.a;
            }
        }));
        if (!this.am) {
            hh();
        } else {
            be();
            fdil.d(lvk.a(this), null, null, new doru(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        if (defpackage.fctx.a == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r10.a(r11, r0) != r1) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bc(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dort dortVar;
        dosh doshVarAW;
        Object objA;
        if (fcxyVar instanceof dort) {
            dortVar = (dort) fcxyVar;
            int i = dortVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dortVar.d = i - Integer.MIN_VALUE;
            } else {
                dortVar = new dort(this, fcxyVar);
            }
        }
        Object obj = dortVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dortVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            doshVarAW = aW();
            if (doshVarAW != dosh.a) {
                dortVar.a = null;
                dortVar.e = null;
                dortVar.d = 3;
            } else {
                addy addyVar = this.ao;
                if (addyVar == null) {
                    fdbq.c("accountSignIn");
                    addyVar = null;
                }
                dortVar.a = fdatVar;
                dortVar.e = doshVarAW;
                dortVar.d = 1;
                objA = addyVar.a(dortVar);
                if (objA != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        dosh doshVar = dortVar.e;
        Object obj2 = dortVar.a;
        fctl.b(obj);
        doshVarAW = doshVar;
        fdatVar = obj2;
        objA = obj;
        if (!((Boolean) objA).booleanValue()) {
            addy addyVar2 = this.ao;
            if (addyVar2 == null) {
                fdbq.c("accountSignIn");
                addyVar2 = null;
            }
            dortVar.a = null;
            dortVar.e = null;
            dortVar.d = 2;
            addyVar2.a.a();
        }
        dortVar.a = null;
        dortVar.e = null;
        dortVar.d = 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void be() {
        fdil.d(lvk.a(this), null, null, new dorv(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean bj() {
        return aW() == dosh.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final adgp bk() {
        adgp adgpVar = this.ap;
        if (adgpVar != null) {
            return adgpVar;
        }
        fdbq.c("logger");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eefb, defpackage.kc, defpackage.dn
    public final Dialog gK(Bundle bundle) {
        Dialog dialogGK = super.gK(bundle);
        final eefa eefaVar = (eefa) dialogGK;
        eefaVar.setOnShowListener(new DialogInterface.OnShowListener() { // from class: dorj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                eefa eefaVar2 = eefaVar;
                eefaVar2.a().D(eefaVar2.a().t());
            }
        });
        return dialogGK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dn, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        this.ai.invoke();
    }
}
