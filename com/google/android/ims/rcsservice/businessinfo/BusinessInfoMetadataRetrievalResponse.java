package com.google.android.ims.rcsservice.businessinfo;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dstt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class BusinessInfoMetadataRetrievalResponse extends dstt {
    private static final int ERROR_PERSISTING_METADATA = 201;
    private static final int ERROR_REQUEST_CONNECTION_FAILED = 203;
    private static final int ERROR_REQUEST_TIMEOUT = 202;
    public static final BusinessInfoMetadataRetrievalResponse SUCCESS_RESULT = new BusinessInfoMetadataRetrievalResponse(0);
    public static final BusinessInfoMetadataRetrievalResponse ERROR_PERSISTING_METADATA_RESULT = new BusinessInfoMetadataRetrievalResponse(201);
    public static final BusinessInfoMetadataRetrievalResponse ERROR_REQUEST_TIMEOUT_RESULT = new BusinessInfoMetadataRetrievalResponse(202);
    public static final BusinessInfoMetadataRetrievalResponse ERROR_REQUEST_CONNECTION_FAILED_RESULT = new BusinessInfoMetadataRetrievalResponse(203);
    private static final int ERROR_INVALID_JSON = 204;
    public static final BusinessInfoMetadataRetrievalResponse ERROR_INVALID_JSON_RESULT = new BusinessInfoMetadataRetrievalResponse(ERROR_INVALID_JSON);
    public static final BusinessInfoMetadataRetrievalResponse ERROR_UNKNOWN_RESULT = new BusinessInfoMetadataRetrievalResponse(1);
    public static final Parcelable.Creator<BusinessInfoMetadataRetrievalResponse> CREATOR = new Parcelable.Creator<BusinessInfoMetadataRetrievalResponse>() { // from class: com.google.android.ims.rcsservice.businessinfo.BusinessInfoMetadataRetrievalResponse.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BusinessInfoMetadataRetrievalResponse createFromParcel(Parcel parcel) {
            return new BusinessInfoMetadataRetrievalResponse(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BusinessInfoMetadataRetrievalResponse[] newArray(int i) {
            return new BusinessInfoMetadataRetrievalResponse[i];
        }
    };

    /* compiled from: PG */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResultCode {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private BusinessInfoMetadataRetrievalResponse(int i) {
        this.code = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
        parcel.writeString(this.description);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BusinessInfoMetadataRetrievalResponse(Parcel parcel) {
        this.code = parcel.readInt();
        this.description = parcel.readString();
    }
}
