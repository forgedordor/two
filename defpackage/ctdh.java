package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctdh extends ctdm {
    public MessageCoreData a;
    public Uri b;
    public int c;
    public ekgb d;
    public byte e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctdm
    public final void a(ekgb ekgbVar) {
        if (ekgbVar == null) {
            throw new NullPointerException("Null recipients");
        }
        this.d = ekgbVar;
    }
}
