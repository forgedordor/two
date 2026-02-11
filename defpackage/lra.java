package defpackage;

import android.widget.EditText;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lra {
    public final EditText a;
    public final lrl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lra(EditText editText) {
        this.a = editText;
        lrl lrlVar = new lrl(editText);
        this.b = lrlVar;
        editText.addTextChangedListener(lrlVar);
        editText.setEditableFactory(lrb.a());
    }
}
