package defpackage;

import android.net.Uri;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atmu extends dqye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atmu() {
        super("file_processing");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ldqyd; */
    /* JADX DEBUG: Possible override for method dqye.a()Ldqsy; */
    @Override // defpackage.dqye
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final atmt b() {
        ah();
        return new atmt(this.c, this.a, this.b, this.d.g(), this.e.g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(aubx aubxVar) {
        if (aubxVar == null) {
            this.a.putNull("content_type");
        } else {
            this.a.put("content_type", aubxVar.toByteArray());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(eyfn eyfnVar) {
        if (eyfnVar == null) {
            this.a.putNull("encryption_metadata");
        } else {
            this.a.put("encryption_metadata", eyfnVar.toByteArray());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Uri uri) {
        if (uri == null) {
            this.a.putNull("file_uri");
        } else {
            this.a.put("file_uri", uri.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(epwc epwcVar) {
        int iIntValue = atmx.c().intValue();
        int iIntValue2 = atmx.c().intValue();
        if (iIntValue2 < 60700) {
            dqru.x("mls_file_metadata", iIntValue2);
        }
        if (iIntValue >= 60700) {
            if (epwcVar == null) {
                this.a.putNull("mls_file_metadata");
            } else {
                this.a.put("mls_file_metadata", epwcVar.toByteArray());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str) {
        dqru.v(this.a, "transfer_handle", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(aucj aucjVar) {
        if (aucjVar == null) {
            this.a.putNull("upload_result");
        } else {
            this.a.put("upload_result", aucjVar.toByteArray());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Function function) {
        String[] strArr = atmx.a;
        af(new atmv((atmw) function.apply(new atmw())));
    }
}
