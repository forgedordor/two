package defpackage;

import android.content.Context;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mni implements mdb {
    private final mcy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mni(mcy mcyVar) {
        this.a = mcyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mdb
    public final /* bridge */ /* synthetic */ mdd a(Context context, mag magVar, maj majVar, mdc mdcVar, Executor executor, mcv mcvVar, List list, boolean z) {
        return new mnk(context, this.a, magVar, majVar, mdcVar, executor, list, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public mni() {
        this(new DefaultVideoFrameProcessor$Factory.Builder().build());
    }
}
