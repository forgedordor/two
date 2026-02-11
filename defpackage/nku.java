package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nku implements mdb {
    private final mcy a = new nkt();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mdb
    public final mdd a(Context context, mag magVar, maj majVar, mdc mdcVar, Executor executor, mcv mcvVar, List list, boolean z) {
        try {
            return ((mdb) Class.forName("androidx.media3.effect.SingleInputVideoGraph$Factory").getConstructor(mcy.class).newInstance(this.a)).a(context, magVar, majVar, mdcVar, executor, mcvVar, list, z);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
