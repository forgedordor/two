package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.user.profile.photopicker.edit.EditActivity;
import com.google.android.libraries.user.profile.photopicker.edit.EditablePhotoView;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edni extends rtp {
    final /* synthetic */ EditActivity a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public edni(EditActivity editActivity, int i, int i2) {
        super(i, i2);
        this.a = editActivity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rtp, defpackage.rua
    public final void a(Drawable drawable) {
        EditActivity editActivity = this.a;
        editActivity.A.c();
        editActivity.D();
        editActivity.B();
        editActivity.C.g();
        editActivity.C.setVisibility(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    @Override // defpackage.rua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void b(Object obj, ruk rukVar) throws Resources.NotFoundException {
        boolean z;
        Bitmap bitmap = (Bitmap) obj;
        EditActivity editActivity = this.a;
        EditablePhotoView editablePhotoView = editActivity.A;
        Drawable drawable = editablePhotoView.a;
        if (drawable != null) {
            drawable.setCallback(null);
            Drawable drawable2 = editablePhotoView.a;
            if (!(drawable2 instanceof BitmapDrawable) || bitmap != ((BitmapDrawable) drawable2).getBitmap()) {
                z = (editablePhotoView.a.getIntrinsicWidth() == bitmap.getWidth() && editablePhotoView.a.getIntrinsicHeight() == bitmap.getHeight()) ? false : true;
                editablePhotoView.i = 0.0f;
                editablePhotoView.c();
            }
            editActivity.B.setVisibility(8);
            editActivity.C.setVisibility(8);
            editActivity.D.E(3);
            editActivity.A.setVisibility(0);
            if (editActivity.A.getAlpha() == 0.0f) {
                editActivity.A.animate().alpha(1.0f).setInterpolator(new lud()).start();
            }
            editActivity.x.h.f(editActivity, new lvz() { // from class: ednh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.lvz
                public final void a(Object obj2) {
                    if (((edof) obj2).c() != 2) {
                        this.a.a.C();
                    }
                }
            });
        }
        z = false;
        if (editablePhotoView.a == null) {
            editablePhotoView.a = new BitmapDrawable(editablePhotoView.getResources(), bitmap);
            editablePhotoView.a.setCallback(editablePhotoView);
        }
        editablePhotoView.d(z);
        editablePhotoView.requestLayout();
        editablePhotoView.invalidate();
        editablePhotoView.f = true;
        editActivity.B.setVisibility(8);
        editActivity.C.setVisibility(8);
        editActivity.D.E(3);
        editActivity.A.setVisibility(0);
        if (editActivity.A.getAlpha() == 0.0f) {
        }
        editActivity.x.h.f(editActivity, new lvz() { // from class: ednh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lvz
            public final void a(Object obj2) {
                if (((edof) obj2).c() != 2) {
                    this.a.a.C();
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rua
    public final void e(Drawable drawable) {
        EditActivity editActivity = this.a;
        editActivity.A.c();
        editActivity.D();
        editActivity.B();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rtp, defpackage.rua
    public final void f(Drawable drawable) throws Resources.NotFoundException {
        EditActivity editActivity = this.a;
        editActivity.D();
        editActivity.B.setVisibility(0);
        editActivity.D.E(5);
        editActivity.A.setVisibility(8);
    }
}
