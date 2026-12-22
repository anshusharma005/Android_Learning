package com.example.androidlearning.scope_functions

data class User(
    var id: Int,
    var name: String,
)

class ScopeFunction {
    private var user: User? = null

    init {
        user = User(
            id = 1, name = "Anshu"
        )
    }

    // this is used for object configuration
    fun applyReturnsCurrentObject(): User? {
        return user?.apply {
            name = "Test"
            id = 9
        }
    }

    // this is used for side effects
    fun alsoForSideEffect() {
        user?.also { (id, name) ->
            println("Name $name and id $id")
        }
    }

    //these are lambda functions - let, run, with
    fun restScopeFunction(): Triple<String?, String?, Int?> {
        val result1 = user?.let {
            println("Name ${it.name}")
            it.name
        }

        val result2: String? = user?.run {
            name = "Updated Anshu"
            "User #$id is $name" // returned as result2
        }

        val result3: Int? = user?.let { currentUser ->
            with(currentUser) {
                println("Reading user: $name")
                id * 10
            }
        }

        return Triple(result1, result2, result3)
    }
}