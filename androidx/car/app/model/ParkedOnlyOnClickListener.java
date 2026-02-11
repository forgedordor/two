package androidx.car.app.model;

import defpackage.cmb;
import defpackage.col;

/* compiled from: PG */
@cmb
/* loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements col {
    private final col mListener;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ParkedOnlyOnClickListener(col colVar) {
        this.mListener = colVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ParkedOnlyOnClickListener create(col colVar) {
        colVar.getClass();
        return new ParkedOnlyOnClickListener(colVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.col
    public void onClick() {
        this.mListener.onClick();
    }
}
