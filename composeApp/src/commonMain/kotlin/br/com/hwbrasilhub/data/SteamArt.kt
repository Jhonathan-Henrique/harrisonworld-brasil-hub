package br.com.hwbrasilhub.data

/**
 * Endereços das artes oficiais na CDN pública da Steam.
 * As imagens não são copiadas para dentro do app: são carregadas direto da loja.
 */
private const val CDN = "https://shared.akamai.steamstatic.com/store_item_assets/steam/apps"

class Art(private val appId: Int, cover: String, hero: String, wide: String, private val shotIds: List<String>) {
    val cover = "$CDN/$appId/$cover/library_capsule_2x.jpg"
    val hero = "$CDN/$appId/$hero/library_hero.jpg"
    val wide = "$CDN/$appId/$wide/capsule_616x353.jpg"
    val shots: List<Shot> = shotIds.map { Shot("$CDN/$appId/$it/ss_$it.600x338.jpg", "$CDN/$appId/$it/ss_$it.1920x1080.jpg") }
}

class Shot(val thumb: String, val full: String)

internal val steamArt: Map<Int, Art> = mapOf(
    3148160 to Art(
        appId = 3148160,
        cover = "7ce025acfb7ffaebfc0a727199e00cac1a8737e2",
        hero = "515f833024cfbb64ad650909c3d1f851797bfadc",
        wide = "92a6b75273d09b6e279c264978f2503cdfbc67c4",
        shotIds = listOf(
            "e95d0900a8d8313275bc46fc4051c0acea5de21f",
            "b76b0c058d29e8d7685b13bf2c77f62d411f3aa2",
            "2bec79f177f3c4da0dad60ad3153820e044599ee",
            "d38835618718615d8a1d2ecf250d5615c2fd6b4c",
            "8198d013ced55ca34c1aa6d101e660379b2db21b",
            "bae0f96a6f2877ef8b773c1c699ce796d11870ef",
        ),
    ),
    3070450 to Art(
        appId = 3070450,
        cover = "ad7b454355957790e29ec2434e67319a4eaa123d",
        hero = "fc5b32e11e47ed95a8564ad245740bbfe983f040",
        wide = "31d256acec6548bda30da5ae9344caf397c6a6fd",
        shotIds = listOf(
            "24a7a775fb828f272c23accfd11a7b26d696201b",
            "63d404cbf93be5e07501e58bd6ada43b0664ef84",
            "62065d64fbe784eeaf8d574d145891bb09582fb5",
            "a460050257277f95622674137c3f7be865776176",
            "d21666cff2e475cddac26f165c6891bc29677fd1",
            "5e06a69ecd86637226c83881a7ae49f10b754bbd",
        ),
    ),
    2372240 to Art(
        appId = 2372240,
        cover = "8171211d9be8068fc5e7dee6869c5ecf4d172d2f",
        hero = "38e1aafb7fa2440f7f595622d703b3d494115d45",
        wide = "6049cf87d05c06ac2397c86fe4f5e49acfa07c09",
        shotIds = listOf(
            "e1425a24b061042dd7a5db09123c3afb82cd3519",
            "9b4a2aa276999328d15d4ca26090bbce1797464e",
            "7e54c970b2c300020a2952299503bfd07e0d0c58",
            "1a1d56a210a9cd26d1330cfc137ac5a815811395",
            "911f0080ec545407602a7675a6860b105b1e0cd5",
            "6b73a8e3c57d66248284dd61a3a5679223e04372",
        ),
    ),
    4587610 to Art(
        appId = 4587610,
        cover = "25db4c51f1bb478dd84a97e362183a528ee05b5c",
        hero = "8ebc0c916bcce997acaa9f870f412d59ed35f45a",
        wide = "d6febad869db95415b37b609de5d8b4fee354b98",
        shotIds = listOf(
            "7a5ccedb875bed32d0e2e4ff6fdfdf8a905aa3f7",
            "a0e435b656a5248b51308ee3eb62103d87fcadaa",
            "9887103778a025763a3470cb70a074769a7492cb",
            "76e1b73d3155ec507329f5bdec056a4655664e45",
            "14c2b5537f4c80531075b29b7e8a6d5d2fb9ba23",
            "171e7100f8c3745e785422ed15dfe70c9be353b8",
        ),
    ),
    3332060 to Art(
        appId = 3332060,
        cover = "c459f91679f61a608ad36b52a606f370286679d0",
        hero = "7de1f1e0d4afe2bf5876038e7f9536bdca182e32",
        wide = "5ed2695eb3844f76884e751445b9dd4a8edae490",
        shotIds = listOf(
            "e1345761087cc137b07ee550a33c54c5ad8325e9",
            "757ad2eb945cd858a9284b72cf7569a6bfc952f4",
            "74cec3616913428b850d2e296838cf90f561f94c",
            "ea91839f9e0b55cd86476a5d1263e4da3ac26f4b",
            "e6b08186a9858a2b2f025613c9b70e906e416d3d",
            "4a93932a0c75453d552ba02cef1ab6891d90e69a",
        ),
    ),
    3926160 to Art(
        appId = 3926160,
        cover = "017fff315f914cb45aa090f9bf0a9b62173d8c60",
        hero = "9e2c66cdf3d40662a077c280ceb834db1510a6aa",
        wide = "589f5ee8eca3ddf253ba9005126b64626f8cf731",
        shotIds = listOf(
            "28a7593d4ce2de98b5c2a4c18027545c7271bdc7",
            "54b7bee185ffb332d0ea6765f6f6f809e5cdfbaf",
            "d68e4ca0974aca07711e710beaa8d895921535b6",
            "9ebf968189af8527116a69939c8859df818d49af",
            "38d31ad0e80ae04eb58cb9dcede9918d8a1e4047",
            "300d4cd4615ce9ce1e296630bb032d8dbc661a54",
        ),
    ),
    3573190 to Art(
        appId = 3573190,
        cover = "27742f820bf16080e343eb8be7d91622cdd7f13c",
        hero = "fb11cdae01f0e30b473b1b03aefda3f53307adaf",
        wide = "1ad3dee2678d8acab15aec7655480799a8d33df8",
        shotIds = listOf(
            "8a9cfd11dc0cb4d2ff6d2a84a7acccf9b657cfcb",
            "c3d248df01a4f7843ab98428acec72414e180fdb",
            "88d4483d02a3ac8121d9bd7626b456fd703370b8",
            "54bf0ab1cc18a70c2d4d2316b1921ec6a7cc6870",
            "8dd4d4de901f75546837754869e804a99ac37775",
            "335b57b77ab9992e98519e9ab058dfc67c3fd821",
        ),
    ),
    3767420 to Art(
        appId = 3767420,
        cover = "24395560c4381362fd85e95905c6550368b8c085",
        hero = "50b810458a1468ea2d0d28f3b15ecedb2fa1e134",
        wide = "9c38b2e97fcb25f7e2428dc23ebd7b3b1d28489c",
        shotIds = listOf(
            "bc5a5a4535d9b3e71fe1203f55a652738192afe9",
            "d53e25328d85802c947b9b98cd24e73c735b7564",
            "2a92cb715891c0da0bf5530377f260ee82e74f23",
            "7c9ebfefe5d60446d8ae8433aa7c77896418625a",
            "e7bac5012df5ddd2b817086fc1858c9806153821",
            "af6735c7f58b6894e976ed436e5f8259bbf729cc",
        ),
    ),
)

internal val dlcArt: Map<Int, String> = mapOf(
    4010300 to "$CDN/4010300/6feea0cbaa77c2bf25b32391f3adc2e5769d3cc1/header.jpg",
    4010310 to "$CDN/4010310/efcd865d35b445f5a11990f180a4308c792614a9/header.jpg",
    4010320 to "$CDN/4010320/9f2289711c3e71eeaed8e57cb624b1b0dd5c1e7e/header.jpg",
    4010370 to "$CDN/4010370/2f31539066e7328b1ab89eea7714b49e155933d4/header.jpg",
    4010380 to "$CDN/4010380/e439f98256430f8e6a7a791ea7a99db8df9f66d2/header.jpg",
    4010390 to "$CDN/4010390/adce3c9c589c5bccb5dee9f81bb7f159290e1cc7/header.jpg",
    4010720 to "$CDN/4010720/ce65950300caeae4d39470e966d1d38475a8dcfa/header.jpg",
    4010730 to "$CDN/4010730/9bd1345d4f47410aa4208a10f783ab5bd567e546/header.jpg",
    5287380 to "$CDN/5287380/e241b84aa5b6a8683d86bb9ea373e92a6617935c/header.jpg",
)
