package defpackage;

import android.app.PendingIntent;
import com.google.android.rcs.client.messaging.AutoValue_CreateGroupRequest;
import com.google.android.rcs.client.messaging.CreateGroupRequest;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efbr extends efdl {
    private PendingIntent a;
    private String b;
    private String c;
    private ekgb d;
    private Optional e = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdl
    public final CreateGroupRequest a() {
        String str;
        String str2;
        ekgb ekgbVar;
        PendingIntent pendingIntent = this.a;
        if (pendingIntent != null && (str = this.b) != null && (str2 = this.c) != null && (ekgbVar = this.d) != null) {
            return new AutoValue_CreateGroupRequest(pendingIntent, str, str2, ekgbVar, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" intent");
        }
        if (this.b == null) {
            sb.append(" id");
        }
        if (this.c == null) {
            sb.append(" subject");
        }
        if (this.d == null) {
            sb.append(" member");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdl
    public final void b(String str) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdl
    public final void c(PendingIntent pendingIntent) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null intent");
        }
        this.a = pendingIntent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdl
    public final void d(List list) {
        this.d = ekgb.n(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdl
    public final void e(evqs evqsVar) {
        this.e = Optional.of(evqsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efdl
    public final void f(String str) {
        if (str == null) {
            throw new NullPointerException("Null subject");
        }
        this.c = str;
    }
}
