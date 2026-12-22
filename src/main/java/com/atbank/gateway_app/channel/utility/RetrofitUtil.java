package com.atbank.gateway_app.channel.utility;

import com.atbank.gateway_app.utility.Util;
import com.google.gson.JsonElement;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;


// **************8
/*
    Burada: Gateway servis siniflarinda yapilan
    "request uzerinden response uret ve response'un body'sini dondur"
    islemlerinin tekrar tekrar yazilmasina engel olundu.
 */
// Buradan -> RetrofitConfiguration
public final class RetrofitUtil
{
    private RetrofitUtil() {}

    public static <E> E callGenericBlock(Call<E> request)
    {
        try
        {
            Response<E> response = request.execute();

            if(!response.isSuccessful())
            {
                System.err.println("Unsuccessful response. Response error: " + response.errorBody().string());
            }

            return response.body();
        }
        catch (IOException | RuntimeException e)
        {
            Util.showGeneralExceptionInfo(e);
            return null;
        }
    }
}
