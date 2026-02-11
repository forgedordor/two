package defpackage;

import android.content.Context;
import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ageh implements afyw {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ageh(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afyw
    public final /* bridge */ /* synthetic */ Object a(afzv afzvVar, fcxy fcxyVar) {
        Intent intent = new Intent();
        intent.setAction("com.google.chat.smartmessaging.penpal.PHOTOBOOTH");
        intent.putExtra("imageUri", ((ageg) afzvVar).a);
        this.a.startActivity(intent);
        return fctx.a;
    }
}
