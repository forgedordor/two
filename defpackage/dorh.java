package defpackage;

import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dorh {
    public final View a;
    private final fctc c = fctd.a(new fdae() { // from class: dorc
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return (RadioGroup) this.a.a.findViewById(R.id.gallery_google_photos_select_button_group);
        }
    });
    private final fctc d = fctd.a(new fdae() { // from class: dord
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            View childAt = this.a.d().getChildAt(0);
            childAt.getClass();
            return (RadioButton) childAt;
        }
    });
    public final fctc b = fctd.a(new fdae() { // from class: dore
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            View childAt = this.a.d().getChildAt(1);
            childAt.getClass();
            return (RadioButton) childAt;
        }
    });
    private final fctc e = fctd.a(new fdae() { // from class: dorf
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return (Button) this.a.a.findViewById(R.id.gallery_google_photos_option_tray_neutral_button);
        }
    });
    private final fctc f = fctd.a(new fdae() { // from class: dorg
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return (Button) this.a.a.findViewById(R.id.gallery_google_photos_option_tray_positive_button);
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dorh(View view) {
        this.a = view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Button a() {
        Object objA = this.e.a();
        objA.getClass();
        return (Button) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Button b() {
        Object objA = this.f.a();
        objA.getClass();
        return (Button) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final RadioButton c() {
        return (RadioButton) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final RadioGroup d() {
        Object objA = this.c.a();
        objA.getClass();
        return (RadioGroup) objA;
    }
}
