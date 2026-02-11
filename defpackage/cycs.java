package defpackage;

import com.google.android.gms.auth.folsom.SharedKey;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cycs implements fdap {
    public static final cycs a = new cycs();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        SharedKey sharedKey = (SharedKey) obj;
        sharedKey.getClass();
        return "Version: " + sharedKey.a + "\nKeyMaterial: " + Arrays.toString(sharedKey.b) + "\n\n";
    }
}
