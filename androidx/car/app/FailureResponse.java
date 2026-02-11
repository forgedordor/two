package androidx.car.app;

import android.os.RemoteException;
import android.util.Log;
import defpackage.cmb;
import defpackage.cre;
import j$.util.Objects;
import java.security.InvalidParameterException;

/* compiled from: PG */
@cmb
/* loaded from: classes.dex */
public final class FailureResponse {
    public static final int BUNDLER_EXCEPTION = 1;
    public static final int ILLEGAL_STATE_EXCEPTION = 2;
    public static final int INVALID_PARAMETER_EXCEPTION = 3;
    public static final int REMOTE_EXCEPTION = 6;
    public static final int RUNTIME_EXCEPTION = 5;
    public static final int SECURITY_EXCEPTION = 4;
    public static final int UNKNOWN_ERROR = 0;
    private final int mErrorType;
    private final String mStackTrace;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FailureResponse() {
        this.mStackTrace = null;
        this.mErrorType = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (!(obj instanceof FailureResponse)) {
            return false;
        }
        FailureResponse failureResponse = (FailureResponse) obj;
        return this.mErrorType == failureResponse.mErrorType && Objects.equals(this.mStackTrace, failureResponse.mStackTrace);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getErrorType() {
        return this.mErrorType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getStackTrace() {
        String str = this.mStackTrace;
        str.getClass();
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mErrorType), this.mStackTrace);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public FailureResponse(Throwable th) {
        th.getClass();
        this.mStackTrace = Log.getStackTraceString(th);
        this.mErrorType = th instanceof cre ? 1 : th instanceof IllegalStateException ? 2 : th instanceof InvalidParameterException ? 3 : th instanceof SecurityException ? 4 : th instanceof RuntimeException ? 5 : th instanceof RemoteException ? 6 : 0;
    }
}
