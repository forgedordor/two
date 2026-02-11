package defpackage;

import android.app.appsearch.GenericDocument;
import android.app.appsearch.Migrator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ajg extends Migrator {
    final /* synthetic */ agc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajg(agc agcVar) {
        this.a = agcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final GenericDocument onDowngrade(int i, int i2, GenericDocument genericDocument) {
        agc agcVar = this.a;
        afv afvVarB = air.b(genericDocument);
        afv afvVarC = agcVar.c();
        return afvVarB.equals(afvVarC) ? genericDocument : air.a(afvVarC);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final GenericDocument onUpgrade(int i, int i2, GenericDocument genericDocument) {
        agc agcVar = this.a;
        afv afvVarB = air.b(genericDocument);
        afv afvVarA = agcVar.a(i, i2, afvVarB);
        return afvVarB.equals(afvVarA) ? genericDocument : air.a(afvVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean shouldMigrate(int i, int i2) {
        return this.a.b(i, i2);
    }
}
