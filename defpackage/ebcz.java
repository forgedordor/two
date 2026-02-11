package defpackage;

import java.net.ServerSocket;
import java.net.Socket;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ebcz extends ebev {
    protected abstract ebev a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebev
    protected final ServerSocket b(ServerSocket serverSocket) {
        return a().b(serverSocket);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebev
    protected final Socket c(Socket socket) {
        return a().c(socket);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebev
    protected final SSLServerSocket d(SSLServerSocket sSLServerSocket) {
        return a().d(sSLServerSocket);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebev
    protected final SSLSocket e(SSLSocket sSLSocket) {
        return a().e(sSLSocket);
    }
}
