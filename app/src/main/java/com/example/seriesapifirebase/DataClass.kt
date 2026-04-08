package com.example.seriesapifirebase

data class TvShow(
    var id :Int =0,
    var name:String ="",
    var image :ShowImage?=null
){
    //helper to get the actual URL string easily
    fun getImageURL():String{
        return image?.medium?:""
    }
}

data class ShowImage(
    var medium: String=""
)