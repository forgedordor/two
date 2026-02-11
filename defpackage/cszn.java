package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cszn {
    public String a;
    public String b;
    public Optional c = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ParticipantColor participantColor) {
        this.c = Optional.ofNullable(participantColor);
    }
}
