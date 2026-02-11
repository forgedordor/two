package com.google.android.libraries.onegoogle.owners.mdi;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class MdiNotAvailableException extends Exception {

    /* compiled from: PG */
    public static final class ApiNotConnectedException extends MdiNotAvailableException {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public ApiNotConnectedException() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public ApiNotConnectedException(Throwable th) {
            super(th);
        }
    }

    /* compiled from: PG */
    public static final class DeveloperErrorException extends MdiNotAvailableException {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public DeveloperErrorException() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public DeveloperErrorException(Throwable th) {
            super(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected MdiNotAvailableException() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    protected MdiNotAvailableException(Throwable th) {
        super(th);
    }
}
